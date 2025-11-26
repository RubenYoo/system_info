package fm.jewishmusic.system_info

import android.content.Context
import android.telephony.SubscriptionManager
import androidx.annotation.NonNull

import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import io.flutter.plugin.common.MethodChannel.MethodCallHandler
import io.flutter.plugin.common.MethodChannel.Result

class SystemInfoPlugin: FlutterPlugin, MethodCallHandler {
    private lateinit var channel : MethodChannel
    private lateinit var context: Context

    override fun onAttachedToEngine(@NonNull flutterPluginBinding: FlutterPlugin.FlutterPluginBinding) {
        channel = MethodChannel(flutterPluginBinding.binaryMessenger, "system_sim_info")
        channel.setMethodCallHandler(this)
        context = flutterPluginBinding.applicationContext
    }

    override fun onMethodCall(@NonNull call: MethodCall, @NonNull result: Result) {
        if (call.method == "getIccid") {
            val iccid = getPrivilegedIccid()
            if (iccid != null) {
                result.success(iccid)
            } else {
                result.success(null)
            }
        } else {
            result.notImplemented()
        }
    }

    private fun getPrivilegedIccid(): String? {
        try {
            val subscriptionManager = context.getSystemService(Context.TELEPHONY_SUBSCRIPTION_SERVICE) as SubscriptionManager

            val infoList = subscriptionManager.activeSubscriptionInfoList

            if (infoList != null && infoList.isNotEmpty()) {
                // Return the ICCID of the first active SIM
                return infoList[0].iccId
            }
        } catch (e: Exception) {
            // Catch security exceptions if permissions are missing
            println("SystemSimInfo Error: ${e.message}")
        }
        return null
    }

    override fun onDetachedFromEngine(@NonNull binding: FlutterPlugin.FlutterPluginBinding) {
        channel.setMethodCallHandler(null)
    }
}