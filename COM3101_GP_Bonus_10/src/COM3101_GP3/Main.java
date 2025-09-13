package COM3101_GP3;

public class Main {
    
    public static void main(String[] args) {
        RestaurantModel model = new RestaurantModel();
        RestaurantView view = new RestaurantView();
        RestaurantController controller = new RestaurantController();

        view.setController(controller);
        controller.setModel(model);
        controller.setView(view);
        model.setController(controller);

        view.setupTableUI();
        controller.initializeView();
        view.setVisible(true);
    }
}
