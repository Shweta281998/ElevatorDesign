import java.util.PriorityQueue;

public class ElevatorController {
    PriorityQueue<Integer> upMinPQ;
    PriorityQueue<Integer> downPQ;

    ElevatorCar elevatorCar;

    public ElevatorController(ElevatorCar elevatorCar)
    {
        this.elevatorCar= elevatorCar;
        upMinPQ = new PriorityQueue<>();
        downPQ = new PriorityQueue<>();


    }

    public void submitExternalRequest(int floor,Direction direction)
    {
        if(direction== Direction.DOWN)
        {
            downPQ.offer(floor);
        }
        else {
            upMinPQ.offer(floor);
        }
    }

    public void submitInternalRequest(int floor)
    {

    }

    public void ControlElevator()
    {
        while(true)
        {

        }
    }
}
