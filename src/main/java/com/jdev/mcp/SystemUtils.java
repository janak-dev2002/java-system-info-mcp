package com.jdev.mcp;

import java.io.File;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.OperatingSystemMXBean;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class SystemUtils {

    /**
     * Get comprehensive system information
     */
    public Map<String, Object> getSystemInfo() {

        Map<String, Object> info = new HashMap<>();

        info.put("os", getOSInfo());
        info.put("memory", getMemoryInfo());
        info.put("cpu", getCPUInfo());
        info.put("disk", getDiskInfo());
        info.put("runtime", getRuntimeInfo());

        return info;
    }

    /**
     * Get Operating System information
     */
    public Map<String, String> getOSInfo() {
        Map<String, String> osInfo = new HashMap<>();

        osInfo.put("name", System.getProperty("os.name"));
        osInfo.put("version", System.getProperty("os.version"));
        osInfo.put("architecture", System.getProperty("os.arch"));
        osInfo.put("user", System.getProperty("user.name"));
        osInfo.put("userHome", System.getProperty("user.home"));
        osInfo.put("userDir", System.getProperty("user.dir"));

        return osInfo;
    }

    /**
     * Get Memory information
     */
    public Map<String, String> getMemoryInfo() {
        Map<String, String> memInfo = new HashMap<>();

        MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
        Runtime runtime = Runtime.getRuntime();

        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long maxMemory = runtime.maxMemory();
        long usedMemory = totalMemory - freeMemory;

        memInfo.put("totalMemory", formatBytes(totalMemory));
        memInfo.put("freeMemory", formatBytes(freeMemory));
        memInfo.put("usedMemory", formatBytes(usedMemory));
        memInfo.put("maxMemory", formatBytes(maxMemory));
        memInfo.put("heapMemoryUsage", memoryBean.getHeapMemoryUsage().toString());
        memInfo.put("nonHeapMemoryUsage", memoryBean.getNonHeapMemoryUsage().toString());

        return memInfo;
    }

    /**
     * Get CPU information
     */
    public Map<String, String> getCPUInfo() {
        Map<String, String> cpuInfo = new HashMap<>();

        OperatingSystemMXBean osBean = ManagementFactory.getOperatingSystemMXBean();

        cpuInfo.put("availableProcessors", String.valueOf(Runtime.getRuntime().availableProcessors()));
        cpuInfo.put("systemLoadAverage", String.valueOf(osBean.getSystemLoadAverage()));
        cpuInfo.put("architecture", osBean.getArch());

        return cpuInfo;
    }

    /**
     * Get Disk information
     */
    public Map<String, String> getDiskInfo() {
        Map<String, String> diskInfo = new HashMap<>();

        File[] roots = File.listRoots();
        StringBuilder rootsInfo = new StringBuilder();

        for (File root : roots) {
            rootsInfo.append(root.getAbsolutePath()).append(": ");
            rootsInfo.append("Total=").append(formatBytes(root.getTotalSpace())).append(", ");
            rootsInfo.append("Free=").append(formatBytes(root.getFreeSpace())).append(", ");
            rootsInfo.append("Usable=").append(formatBytes(root.getUsableSpace()));
            rootsInfo.append("; ");
        }

        diskInfo.put("roots", rootsInfo.toString());

        return diskInfo;
    }

    /**
     * Get Java Runtime information
     */
    public Map<String, String> getRuntimeInfo() {
        Map<String, String> runtimeInfo = new HashMap<>();

        runtimeInfo.put("javaVersion", System.getProperty("java.version"));
        runtimeInfo.put("javaVendor", System.getProperty("java.vendor"));
        runtimeInfo.put("javaHome", System.getProperty("java.home"));
        runtimeInfo.put("jvmName", System.getProperty("java.vm.name"));
        runtimeInfo.put("jvmVersion", System.getProperty("java.vm.version"));
        runtimeInfo.put("jvmVendor", System.getProperty("java.vm.vendor"));

        return runtimeInfo;
    }

    /**
     * Get all system properties
     */
    public Properties getAllSystemProperties() {
        return System.getProperties();
    }

    /**
     * Get specific system property
     */
    public String getSystemProperty(String key) {
        return System.getProperty(key);
    }

    /**
     * Get environment variable
     */
    public String getEnvironmentVariable(String name) {
        return System.getenv(name);
    }

    /**
     * Get all environment variables
     */
    public Map<String, String> getAllEnvironmentVariables() {
        return System.getenv();
    }

    /**
     * Format bytes to human-readable format
     */
    private String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        String pre = "KMGTPE".charAt(exp - 1) + "";
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), pre);
    }
}
