abstract class RobotModule {

    final String moduleId;
    String moduleName;

    RobotModule(String moduleId, String moduleName) {
        this.moduleId = moduleId;
        this.moduleName = moduleName;
    }

    void displayModuleIdentification() {
        System.out.println("Module ID: " + moduleId);
        System.out.println("Module Name: " + moduleName);
    }

    abstract void initialize();

    abstract void executeOperation();
}

class NavigationModule extends RobotModule {

    NavigationModule(String moduleId) {
        super(moduleId, "Navigation");
    }

    @Override
    void initialize() {
        System.out.println("Navigation module initialized. Loading route data...");
    }

    @Override
    void executeOperation() {
        System.out.println("Navigation operation: The robot is moving toward the destination.");
    }
}

class ObjectDetectionModule extends RobotModule {

    ObjectDetectionModule(String moduleId) {
        super(moduleId, "Object Detection");
    }

    @Override
    void initialize() {
        System.out.println("Object detection module initialized. Starting the camera.");
    }

    @Override
    void executeOperation() {
        System.out.println("Object detection operation: Searching for objects in the environment.");
    }
}

class ObstacleAvoidanceModule extends RobotModule {

    ObstacleAvoidanceModule(String moduleId) {
        super(moduleId, "Obstacle Avoidance");
    }

    @Override
    void initialize() {
        System.out.println("Obstacle avoidance module initialized. Activating sensors.");
    }

    @Override
    void executeOperation() {
        System.out.println("Obstacle avoidance operation: Detecting barriers and choosing a safe route.");
    }
}

public class RobotControlSystem {

    public static void main(String[] args) {
        RobotModule[] modules = {
            new NavigationModule("NAV-001"),
            new ObjectDetectionModule("OBJ-002"),
            new ObstacleAvoidanceModule("OBS-003")
        };

        for (RobotModule module : modules) {
            module.displayModuleIdentification();
            module.initialize();
            module.executeOperation();
            System.out.println();
        }
    }
}
