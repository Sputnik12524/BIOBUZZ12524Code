package org.firstinspires.ftc.teamcode.util;

import org.firstinspires.ftc.teamcode.command.Command;
import org.firstinspires.ftc.teamcode.event.EventBus;
import org.firstinspires.ftc.teamcode.event.RobotEvent;

import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;

public class Logger implements AutoCloseable {
    public enum CommandState {INITIALIZE, START, END_INT, END, CANCEL}

    private ArrayBlockingQueue<Object> scheduleQueue = new ArrayBlockingQueue<>(10000);
    private ArrayBlockingQueue<CommandLog> commandQueue = new ArrayBlockingQueue<>(1000);
    private ArrayBlockingQueue<EventLog> eventQueue = new ArrayBlockingQueue<>(1000);
    private ArrayBlockingQueue<ExceptionLog> exceptionQueue = new ArrayBlockingQueue<>(1000);

    private static class CommandLog {
        final Command command;
        final CommandState state;

        CommandLog(Command command, CommandState state) {
            this.command = command;
            this.state = state;
        }
    }

    private static class EventLog {
        final RobotEvent event;

        EventLog(RobotEvent event) {
            this.event = event;
        }
    }
    private void schedule(){
        Object ob = scheduleQueue.peek();
        ob.
    }

    private static class ExceptionLog {
        final Exception exception;

        ExceptionLog(Exception exception) {
            this.exception = exception;
        }
    }

    public void logCommand(Command command, CommandState state){

    }
    public void logException(){

    }

    @Override
    public void close() throws Exception {

    }
}
