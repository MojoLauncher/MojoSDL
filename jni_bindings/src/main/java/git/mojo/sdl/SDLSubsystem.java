package git.mojo.sdl;

import static git.mojo.sdl.SDLConstants.SDL_INIT_AUDIO;
import static git.mojo.sdl.SDLConstants.SDL_INIT_CONTROLLER;
import static git.mojo.sdl.SDLConstants.SDL_INIT_EVERYTHING;

import android.app.Activity;
import android.content.Context;

import git.mojo.sdl.audio.SDLAudioManager;
import git.mojo.sdl.hid.HIDDeviceManager;
import git.mojo.sdl.input.SDLControllerManager;

public class SDLSubsystem {

    private static int mInitializedSubsystems = SDL_INIT_EVERYTHING;
    private static int mCompiledSubsystems = SDL_INIT_EVERYTHING;

    static public void setupAllSubsystems(Activity context) {
        setupSubsystems(context, SDL_INIT_EVERYTHING);
    }

    static public void setupSubsystems(Activity context, int subsystems) {
        SDL.setContext(context);
        SDL.nativeSetupJNI();

        mCompiledSubsystems = SDL.nativeGetCompiledSubsystems();
        mInitializedSubsystems = (subsystems & mCompiledSubsystems);

        if (isSubsystemCompiled(SDL_INIT_AUDIO)) {
            SDLAudioManager.nativeSetupJNI();
        }

        if (isSubsystemCompiled(SDL_INIT_CONTROLLER)) {
            HIDDeviceManager.acquire(context);
            SDLControllerManager.nativeSetupJNI();
        }
    }

    static public void initialize() {
        initialize(mInitializedSubsystems);
    }

    static public void initialize(int subsystems) {
        SDL.setContext(null);
        SDL.setNativeSurface(null);
        System.loadLibrary("SDL3");

        if (isSubsystemCompiled(SDL_INIT_AUDIO)) {
            SDLAudioManager.initialize();
        }

        if (isSubsystemCompiled(SDL_INIT_CONTROLLER)) {
            SDLControllerManager.initialize();
        }
    }

    static boolean isSubsystemInitialized(int subsystem) {
        return (mInitializedSubsystems & subsystem) != 0;
    }

    public static boolean isSubsystemCompiled(int subsystem) {
        return (mCompiledSubsystems & subsystem) != 0;
    }

    static boolean isControllerManagerReady() {
        return isSubsystemInitialized(SDL_INIT_CONTROLLER);
    }

}
