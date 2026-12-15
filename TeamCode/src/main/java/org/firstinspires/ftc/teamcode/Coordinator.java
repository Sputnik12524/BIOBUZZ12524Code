package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.event.EventBus;

public class Coordinator {
    private final EventBus eventBus;
    private final Robot robot;

    public Coordinator(EventBus eventBus, Robot robot) {
        this.eventBus = eventBus;
        this.robot = robot;
        subscribe();
    }

    private void subscribe() {
    }


}
