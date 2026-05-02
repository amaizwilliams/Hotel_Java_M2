package application.configuration;

import application.repository.BedRoomRepository;
import application.repository.BedRoomTypeRepository;
import application.repository.EmployeeRepository;
import application.repository.GuestRepository;
import application.service.*;
import application.service.outputs.*;
import application.service.ports.BedRoomRepositoryPort;
import application.service.ports.EmployeeRepositoryPort;
import application.service.ports.GuestRepositoryPort;
import application.userInterfice.MenuApp;
import application.view.BedRoomView;
import application.view.EmployeeView;
import application.view.GuestView;

public class Config {
    public static MenuApp createMenuApp(){

        GuestRepositoryPort guestRepositoryPort = new GuestRepository();
        GuestService guestService = new GuestServiceImpl(guestRepositoryPort);
        GuestAdminService guestAdminService = new GuestAdminServiceImpl(guestRepositoryPort);
        GuestView guestView = new GuestView(guestService, guestAdminService);

        BedRoomTypeRepository bedRoomTypeRepository = new BedRoomTypeRepository();

        BedRoomRepositoryPort bedRoomRepositoryPort = new BedRoomRepository();
        BedRoomService bedRoomService = new BedRoomServiceImpl(bedRoomRepositoryPort, bedRoomTypeRepository);
        BedRoomView bedRoomView = new BedRoomView(bedRoomService);

        EmployeeRepositoryPort employeeRepositoryPort = new EmployeeRepository();
        EmployeeService employeeService = new EmployeeServiceImpl(employeeRepositoryPort);
        EmployeeAdminService employeeAdminService = new EmployeeAdminServiceImpl(employeeRepositoryPort);
        EmployeeView employeeView = new EmployeeView(employeeService, employeeAdminService);

        return new MenuApp(guestView, bedRoomView, employeeView);
    }
}
