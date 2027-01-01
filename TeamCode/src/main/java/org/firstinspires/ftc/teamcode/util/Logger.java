package org.firstinspires.ftc.teamcode.util;


import org.firstinspires.ftc.teamcode.command.Command;

import org.firstinspires.ftc.teamcode.event.RobotEvent;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;

public class Logger implements AutoCloseable {
    public enum CommandState {SCHEDULED, FINISHED, INTERRUPTED, REJECTED, INITIALIZED}

    File sessionDirectory;

    private static final long startTime = System.nanoTime();
    private volatile boolean running = true;
    private final ArrayBlockingQueue<Log> scheduleQueue = new ArrayBlockingQueue<>(10000);
    private final Object lock = new Object();
    private final Thread loggerThread;
    long lastFlush = System.nanoTime();

    public Logger() {
        String session = "/session: " + System.currentTimeMillis();
        sessionDirectory = new File("/sdcard/FIRST/logs" + session);
        if (!sessionDirectory.mkdirs()) {
            throw new RuntimeException("Папка логгера не создалась");
        }

        loggerThread = new Thread(
                this::writeLoop,
                "Logger"
        );

        loggerThread.start();

    }

    private abstract static class Log {
        final Class<?> aClass;
        final long timestamp;

        public Log(Class<?> aClass) {
            this.aClass = aClass;
            this.timestamp = getTimestamp();
        }

        public String getLog() {
            return "[ " + timestamp + " ]" + " Class:" + aClass.getSimpleName();
        }
    }

    private static class CommandLog extends Log {
        final Command command;
        final CommandState state;

        public CommandLog(Command command, CommandState state, Class<?> aClass) {
            super(aClass);
            this.command = command;
            this.state = state;
        }

        @Override
        public String getLog() {
            return "[ " + timestamp + " ]" + " Class:" + aClass.getSimpleName() + " | " + " Command: "
                    + command.getClass().getSimpleName() + " | State: " + state;
        }
    }

    private static class EventLog extends Log {
        final RobotEvent event;

        public EventLog(RobotEvent event, Class<?> aClass) {
            super(aClass);
            this.event = event;
        }

        @Override
        public String getLog() {
            return "[ " + timestamp + " ]" + " Class:" + aClass.getSimpleName() + " | " + " Event: "
                    + event.getClass().getSimpleName();
        }
    }

    public static class PoseLog extends Log {
        private final double x;
        private final double y;
        private final double heading;

        public PoseLog(Class<?> aClass, double x, double y, double heading) {
            super(aClass);
            this.x = x;
            this.y = y;
            this.heading = heading;
        }

        public String getLog() {
            return x + "," + y + "," + heading;
        }
    }

    private static class ExceptionLog extends Log {
        Exception exception;
        final String stackTrace;

        public ExceptionLog(Exception exception, Class<?> aClass) {
            super(aClass);
            StringWriter writer = new StringWriter();
            exception.printStackTrace(new PrintWriter(writer));

            this.stackTrace = writer.toString();
            this.exception = exception;
        }

        @Override
        public String getLog() {
            return "[ " + timestamp + " ]"
                    + " Class:" + aClass + " | " + " Exception: "
                    + exception + " | Stack Trace: " + stackTrace;
        }
    }


    private void writeLoop() {
        try (
                BufferedWriter allWriter = openWriter("all.log", true);
                BufferedWriter eventWriter = openWriter("event.log", true);
                BufferedWriter commandWriter = openWriter("command.log", true);
                BufferedWriter exceptionWriter = openWriter("exception.log", true);

                RandomAccessFile poseWriter = new RandomAccessFile(new File(sessionDirectory, "pose.csv"), "rw")

        ) {

            while (!scheduleQueue.isEmpty() || running) {
                Log log;
                try {
                    log = scheduleQueue.poll(75, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    continue;
                }

                if (System.nanoTime() - lastFlush > 500000000L) {
                    allWriter.flush();
                    commandWriter.flush();
                    eventWriter.flush();
                    exceptionWriter.flush();
                    lastFlush = System.nanoTime();
                }

                if (log == null) continue;

                String content = log.getLog();
                if (!(log instanceof PoseLog)) {
                    allWriter.write(content);
                    allWriter.newLine();
                }
                if (log instanceof CommandLog) {
                    commandWriter.write(content);
                    commandWriter.newLine();
                } else if (log instanceof EventLog) {
                    eventWriter.write(content);
                    eventWriter.newLine();
                } else if (log instanceof ExceptionLog) {
                    exceptionWriter.write(content);
                    exceptionWriter.newLine();

                } else if (log instanceof PoseLog) {
                    poseWriter.setLength(0);
                    poseWriter.seek(0);
                    poseWriter.write(("x,y,heading\n" + content + "\n")
                            .getBytes(StandardCharsets.UTF_8));

                }

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    private BufferedWriter openWriter(String name, boolean append) throws IOException {
        File file = new File(sessionDirectory, name);
        return new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(file, append),
                        StandardCharsets.UTF_8
                )
        );
    }


    public void logCommand(Command command, CommandState state, Class<?> aClass) {
        CommandLog log = new CommandLog(command, state, aClass);
        add(log);
    }

    public void logException(Exception exception, Class<?> aClass) {
        ExceptionLog log = new ExceptionLog(exception, aClass);
        add(log);
    }

    public void logEvent(RobotEvent event, Class<?> aClass) {
        EventLog log = new EventLog(event, aClass);
        add(log);

    }

    public void logPose(Class<?> aClass, double x, double y, double heading) {
        PoseLog log = new PoseLog(aClass, x, y, heading);
        add(log);
    }

    private static long getTimestamp() {
        return (System.nanoTime() - startTime) / 1000000L;
    }

    private void add(Log log) {
        synchronized (lock) {
            if (running) scheduleQueue.offer(log);
        }
    }


    @Override
    public void close() {
        running = false;
        try {
            loggerThread.join(750);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
