using UnityEngine;
using System.Diagnostics;
using System.IO;

public class LaptopInteract : MonoBehaviour, IInteractable
{
    public void Interact()
    {
        LaunchJavaGame();
    }

    public void StopInteract() { }

    private void LaunchJavaGame()
    {
        string jarPath = Path.Combine(Application.dataPath, "Steamassets", "CyberBreakerGame.jar");

        if (!File.Exists(jarPath))
        {
            UnityEngine.Debug.LogError("❌ ไม่พบไฟล์: " + jarPath);
            return;
        }

        try
        {
            ProcessStartInfo startInfo = new ProcessStartInfo();
            startInfo.FileName = "java";
            startInfo.Arguments = "-jar \"" + jarPath + "\"";
            startInfo.UseShellExecute = true;
            Process.Start(startInfo);
            UnityEngine.Debug.Log("✅ เปิดเกม Java สำเร็จ!");
        }
        catch (System.Exception e)
        {
            UnityEngine.Debug.LogError("❌ เปิดเกมไม่ได้: " + e.Message);
        }
    }
}