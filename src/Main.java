import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        HashMap<String, ArrayList<SWSystem>> allSystems = SWSystemData.getAllSystems();

        ArrayList<SWSystem> webSystems = allSystems.get("Web");

        SWSystem shopSphere = webSystems.get(0);

        for (QualityDimension d : shopSphere.getDimensions()) {

            if (d.getIsoCode().equals("QC.FS")) {
                d.getCriteria().get(0).setMeasuredValue(94);
                d.getCriteria().get(1).setMeasuredValue(91);
            }

            if (d.getIsoCode().equals("QC.RE")) {
                d.getCriteria().get(0).setMeasuredValue(99.2);
                d.getCriteria().get(1).setMeasuredValue(2.1);
            }

            if (d.getIsoCode().equals("QC.PE")) {
                d.getCriteria().get(0).setMeasuredValue(220);
                d.getCriteria().get(1).setMeasuredValue(38);
            }

            if (d.getIsoCode().equals("QC.MA")) {
                d.getCriteria().get(0).setMeasuredValue(72);
                d.getCriteria().get(1).setMeasuredValue(8.5);
            }
        }

        shopSphere.printReport();
    }
}