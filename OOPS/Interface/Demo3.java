package OOPS.Interface;

interface WiFiConnectable{
    void connectToWiFi(String network);
}
interface VoiceContreoller{
    void processToVoiceController(String command);
}
interface BatteryMonitorable{
    int getBatteryLevel();
}
class SmartSpeaker implements WiFiConnectable,VoiceContreoller,BatteryMonitorable{
    public int batteyLevel = 75;

    public void connectToWiFi(String network){
        System.out.println("smart speaker connected to :"+network);
    }
    public void processToVoiceController(String command){
        System.out.println("smartspeaker processing command "+command);
    }
    public int getBatteryLevel(){
        return batteyLevel;
    }
}
class SmartThermostat implements WiFiConnectable, BatteryMonitorable {
    private int batteryLevel = 50;

    public void connectToWiFi(String network) {
        System.out.println("SmartThermostat connected to Wi-Fi: " + network);
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }
}
class SmartFridge implements WiFiConnectable, VoiceContreoller {
    public void connectToWiFi(String network) {
        System.out.println("SmartFridge connected to Wi-Fi: " + network);
    }

    public void processToVoiceController(String command) {
        System.out.println("SmartFridge executing command: " + command);
    }
}
class Demo3{
    public static void main(String[] args) {
      
        WiFiConnectable speaker = new SmartSpeaker();
        WiFiConnectable thermostat = new SmartThermostat();
        WiFiConnectable fridge = new SmartFridge();

        speaker.connectToWiFi("Home_Network");
        thermostat.connectToWiFi("Home_Network");
        fridge.connectToWiFi("Home_Network");

        
        if (speaker instanceof VoiceContreoller) {
            ((VoiceContreoller) speaker).processToVoiceController("Play music");
        }
        if (fridge instanceof VoiceContreoller) {
            ((VoiceContreoller) fridge).processToVoiceController("Set temperature to 4°C");
        }

        if (speaker instanceof BatteryMonitorable) {
            System.out.println("Speaker battery: " + ((BatteryMonitorable) speaker).getBatteryLevel() + "%");
        }

        if (thermostat instanceof BatteryMonitorable) {
            System.out.println("Thermostat battery: " + ((BatteryMonitorable) thermostat).getBatteryLevel() + "%");
        }

        if (fridge instanceof BatteryMonitorable) {
            System.out.println("Fridge battery: " + ((BatteryMonitorable) fridge).getBatteryLevel() + "%");
        } else {
            System.out.println("Fridge is not battery powered.");
        }
    }
}

    