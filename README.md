Smart Home Automation System — Report
Objective

The goal of this project is to develop a Smart Home Automation System using Decorator and Facade design patterns.
The system should allow flexible control of multiple smart devices such as lights, music systems, security cameras, and sprinklers.

Implemented Design Patterns
1. Decorator Pattern

Used to dynamically add new features to devices without modifying their original code.
Each decorator implements the Device interface and wraps another Device object.

Implemented decorators:

EnergySavingDecorator — optimizes power consumption before the device operates.

RemoteAccessDecorator — enables remote control via a secure connection.

VoiceControlDecorator — allows control through voice commands.

These decorators can be combined together.
Example:
Device light = new VoiceControlDecorator(new EnergySavingDecorator(new Light()));

2. Facade Pattern

Used to simplify complex operations and provide a single interface for users.
The class SmartHomeFacade coordinates all devices and provides easy-to-use methods:

activateNightMode()

startPartyMode()

leaveHome()

Each method controls several devices at once (for example, turning lights off, activating cameras, or starting party music).

System Components

Device Interface — defines the operate() method for all devices.

Light — can turn on/off and dim.

MusicSystem — plays music or stops.

SecurityCamera — starts and stops recording.

SprinklerSystem — waters the garden and has an eco mode.

Program Flow

Devices are created.

Some of them are wrapped with decorators (for example, energy saving or voice control).

All devices are passed into the SmartHomeFacade.

The user chooses a mode from the console menu:

Night Mode

Party Mode

Leave Home

Each mode automatically manages several devices together.

Conclusion

Both Decorator and Facade patterns are correctly implemented and combined.
The system is modular, flexible, and extensible.
New devices or decorators can be added easily without changing existing code.
The only missing part is the Thermostat device, which can be added to complete all requirements.
