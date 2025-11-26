import 'package:flutter/foundation.dart';
import 'package:flutter/services.dart';
import 'package:system_info/system_info_platform_interface.dart';

class SystemInfo {
  static const MethodChannel _channel = MethodChannel('system_sim_info');

  Future<String?> getPlatformVersion() {
    return SystemInfoPlatform.instance.getPlatformVersion();
  }

  /// Fetches the ICCID using system privileges.
  /// Returns null if the SIM is missing or permission is denied.
  static Future<String?> getIccid() async {
    try {
      final String? iccid = await _channel.invokeMethod('getIccid');
      return iccid;
    } on PlatformException catch (e) {
      if (kDebugMode) {
        print("SystemSimInfo Error: ${e.message}");
      }
      return null;
    }
  }
}
