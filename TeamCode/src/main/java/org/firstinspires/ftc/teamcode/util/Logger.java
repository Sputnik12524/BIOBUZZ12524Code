package org.firstinspires.ftc.teamcode.util;


import org.firstinspires.ftc.teamcode.R;
import org.firstinspires.ftc.teamcode.command.Command;

import org.firstinspires.ftc.teamcode.event.RobotEvent;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ArrayBlockingQueue;

public class Logger implements AutoCloseable {
    public enum CommandState {SCHEDULED, INITIALIZED, FINISHED, INTERRUPTED, REJECTED}
    File sessionDerictory;
    private double x;
    private double y;
    private double heading;
    private ArrayBlockingQueue<Log> scheduleQueue = new ArrayBlockingQueue<>(10000);

    private static class Log {
        final Class<?> aClass;
        final long timestamp;

        public Log(Class<?> aClass, long timestamp) {
            this.aClass = aClass;
            this.timestamp = timestamp;
        }

        public String getLog() {
            return "[ " + timestamp + " ]" + " Class:" + aClass;
        }
    }

    private static class CommandLog extends Log {
        final Command command;
        final CommandState state;

        public CommandLog(Command command, CommandState state, Class<?> aClass, long timestamp) {
            super(aClass, timestamp);
            this.command = command;
            this.state = state;
        }

        @Override
        public String getLog() {
            String str = "[ " + timestamp + " ]" + " Class:" + aClass + " | " + " Command: "
                    + command + " | State: " + state;
            return str;
        }
    }

    private static class EventLog extends Log {
        final RobotEvent event;

        public EventLog(RobotEvent event, Class<?> aClass, long timestamp) {
            super(aClass, timestamp);
            this.event = event;
        }

        @Override
        public String getLog() {
            String str = "[ " + timestamp + " ]" + " Class:" + aClass + " | " + " Event: "
                    + event;
            return str;
        }
    }

    private static class ExceptionLog extends Log {
        final Exception exception;

        public ExceptionLog(Exception exception, Class<?> aClass, long timestamp) {
            super(aClass, timestamp);
            this.exception = exception;
        }

        @Override
        public String getLog() {
            String str = "[ " + timestamp + " ]"
                    + " Class:" + aClass + " | " + " Exception: "
                    + exception;
            return str;
        }
    }


    private void write() {
        try (
                BufferedWriter allWriter = openWriter("all.log");
                BufferedWriter eventWriter = openWriter("event.log");
                BufferedWriter commandWriter = openWriter("command.log");
                BufferedWriter exceptionWriter = openWriter("exception.log");
                BufferedWriter poseWriter = openWriter("pose.csv");
        ) {
            poseWriter.write("x" + "y" + "heading");

            while (!scheduleQueue.isEmpty()) {
                Log log = scheduleQueue.poll();
                allWriter.write(log.getLog());
                if (log instanceof CommandLog) {
                    commandWriter.write(log.getLog());
                } else if (log instanceof EventLog) {
                    eventWriter.write(log.getLog());
                } else {
                    exceptionWriter.write(log.getLog());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    private BufferedWriter openWriter(String name) throws IOException {
        File file = new File(sessionDerictory, name);
        return new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(file, false),
                        StandardCharsets.UTF_8
                )
        );
    }


    public void logCommand(Command command, CommandState state, Class<?> aClass, long timestamp) {
        CommandLog log = new CommandLog(command, state, aClass, timestamp);
        scheduleQueue.add(log);
    }

    public void logException(Exception exception, Class<?> aClass, long timestamp) {
        ExceptionLog log = new ExceptionLog(exception, aClass, timestamp);
        scheduleQueue.add(log);
    }

    public void logEvent(RobotEvent event, Class<?> aClass, long timestamp) {
        EventLog log = new EventLog(event, aClass, timestamp);
        scheduleQueue.add(log);

    }

    public void setPose(double x, double y, double heading) {
        this.x = x;
        this.y = y;
        this.heading = heading;
    }

    @Override
    public void close() throws Exception {

    }
}
