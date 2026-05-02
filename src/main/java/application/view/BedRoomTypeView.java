package application.view;

import application.domain.BedRoomType;
import application.util.FormValidationUtil;

public class BedRoomTypeView {

    private final BedRoomType bedRoomType;

    public BedRoomTypeView(BedRoomType bedRoomType){
        this.bedRoomType = bedRoomType;
    }

    public void createBedRoomTypeView() {
        System.out.println("Creating a new bedroom type...");
        int idType = FormValidationUtil.validateInt("Ingrese el id del tipo de habitación: ");
        bedRoomType.setIdType(idType);
        String nameType = FormValidationUtil.validateString("Ingrese el nombre del tipo de habitación: ");
        bedRoomType.setType(nameType);
    }
}
