package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.event.EventBus;
import org.firstinspires.ftc.teamcode.event.events.IntakePollenEvent;
import org.firstinspires.ftc.teamcode.event.events.ShootPollenEvent;

public class Coordinator {
    private final EventBus eventBus;
    private final Robot robot;

    public Coordinator(EventBus eventBus, Robot robot) {
        this.eventBus = eventBus;
        this.robot = robot;
        subscribe();
    }

    private void subscribe() {
//        eventBus.subscribe(IntakePollenEvent.class, EventHandler -> {
//            robot.tr.increaseCount();
//        });
//        eventBus.subscribe(ShootPollenEvent.class, EventHandler -> {
//            robot.tr.decreaseCount();
//        });
    }


}
