using UnityEngine;
using System.Diagnostics;
using System.IO;

public class JavaGameLauncher : MonoBehaviour
{
    public void LaunchJavaGame()
    {
        // Path to the jar inside StreamingAssets
        string jarPath = Path.Combine(Application.streamingAssetsPath, "CyberBreakerGame.jar");

        // Launch it using Java
        ProcessStartInfo startInfo = new ProcessStartInfo();
        startInfo.FileName = "java";
        startInfo.Arguments = "-jar \"" + jarPath + "\"";
        startInfo.UseShellExecute = true; // opens in its own window

        Process.Start(startInfo);
    }
}