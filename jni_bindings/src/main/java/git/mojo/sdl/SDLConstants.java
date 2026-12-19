package git.mojo.sdl;

public class SDLConstants {
    // SDL_INIT_* values, mirrored so embedders can request a subset and skip stub classes for unused subsystems.
    public static final int SDL_INIT_AUDIO      = 0x00000010;
    public static final int SDL_INIT_VIDEO      = 0x00000020;
    public static final int SDL_INIT_JOYSTICK   = 0x00000200;
    public static final int SDL_INIT_HAPTIC     = 0x00001000;
    public static final int SDL_INIT_GAMEPAD    = 0x00002000;
    public static final int SDL_INIT_SENSOR     = 0x00008000;
    public static final int SDL_INIT_CAMERA     = 0x00010000;
    public static final int SDL_INIT_EVERYTHING = SDL_INIT_AUDIO | SDL_INIT_VIDEO |
        SDL_INIT_JOYSTICK | SDL_INIT_HAPTIC | SDL_INIT_GAMEPAD | SDL_INIT_SENSOR | SDL_INIT_CAMERA;

    // SDLControllerManager backs all three of these, so it is set up when any are present.
    static final int SDL_INIT_CONTROLLER = SDL_INIT_JOYSTICK | SDL_INIT_GAMEPAD | SDL_INIT_HAPTIC;

    // These match SDL_PowerState
    public static final int SDL_POWERSTATE_UNKNOWN = 0;
    public static final int SDL_POWERSTATE_ON_BATTERY = 1;
    public static final int SDL_POWERSTATE_NO_BATTERY = 2;
    public static final int SDL_POWERSTATE_CHARGING = 3;
    public static final int SDL_POWERSTATE_CHARGED = 4;
}
