package BaseClassutility;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseClass {

	@BeforeSuite
	public void beforeSuite() {
	    startAppiumServer();
	    startEmulator();
	}
	private Process appiumProcess;

	public void startAppiumServer() {
	    try {
	        System.out.println("🚀 Starting Appium Server...");

	        ProcessBuilder builder = new ProcessBuilder(
	                "cmd.exe", "/c", "appium -a 127.0.0.1 -p 4723"
	        );

	        // 👉 Redirect logs to a file (NO flooding of console)
	        builder.redirectOutput(new File("appium-log.txt"));
	        builder.redirectError(new File("appium-error.txt"));

	        appiumProcess = builder.start();

	        // Wait for Appium to start
	        Thread.sleep(5000);

	        System.out.println("✅ Appium server started successfully!");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	private Process emulatorProcess;

	public void startEmulator() {
	    try {
	        String emulatorPath = "C:\\Users\\User\\AppData\\Local\\Android\\Sdk\\emulator\\emulator.exe";
	        String avdName = "Pixel_9";

	        System.out.println("🚀 Launching Android Emulator (Fast Mode): " + avdName);

	        // ⚡ FASTEST FLAGS
	        String command = emulatorPath + " -avd " + avdName
	                + " -no-snapshot-load"
	                + " -no-boot-anim"
	                + " -gpu host"
	                + " -netdelay none"
	                + " -netspeed full";

	        ProcessBuilder builder = new ProcessBuilder("cmd.exe", "/c", command);

	        builder.redirectOutput(new File("emulator-log.txt"));
	        builder.redirectError(new File("emulator-error.txt"));

	        emulatorProcess = builder.start();

	        waitForDeviceToBootFast();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


	public void waitForDeviceToBootFast() {
	    try {
	        System.out.println("⏳ Checking emulator boot progress...");

	        boolean booted = false;

	        // ⏲️ Reduce waiting cycles drastically → 30 attempts * 2 sec = 60 sec
	        for (int i = 0; i < 30; i++) {

	            // Check boot status
	            Process p = Runtime.getRuntime().exec("cmd /c adb shell getprop sys.boot_completed");
	            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
	            String value = br.readLine();

	            Process p2 = Runtime.getRuntime().exec("cmd /c adb shell getprop dev.bootcomplete");
	            BufferedReader br2 = new BufferedReader(new InputStreamReader(p2.getInputStream()));
	            String value2 = br2.readLine();

	            // 🔥 Some emulators return dev.bootcomplete instead of sys.boot_completed
	            if ("1".equals(value) || "1".equals(value2)) {
	                booted = true;
	                break;
	            }

	            Thread.sleep(2000);
	        }

	        if (booted)
	            System.out.println("✅ Emulator booted (FAST mode)!");
	        else
	            System.out.println("⚠️ Emulator FAILED to boot in fast time!");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	@AfterSuite
	public void afterSuite() {
	    stopAppiumServer();
	    stopEmulator();
	}
	public void stopAppiumServer() {
	    try {
	        if (appiumProcess != null) {
	            appiumProcess.destroy();
	            System.out.println("🛑 Appium server stopped.");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public void stopEmulator() {
	    try {
	        System.out.println("🛑 Closing emulator...");

	        // Gracefully kill emulator
	        Runtime.getRuntime().exec("cmd /c adb -s emulator-5554 emu kill");

	        if (emulatorProcess != null) {
	            emulatorProcess.destroy();
	        }

	        System.out.println("✅ Emulator closed successfully.");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

}
