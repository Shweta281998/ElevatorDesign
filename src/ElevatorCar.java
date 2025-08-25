public class ElevatorCar {
    int id;
    ElevatorDisplay display;
    InternalButtons internalButtons;
    ElevatorState elevatorState;
    int currentFloor;
    Direction elevatordirection;
    ElevatorDoor elevatorDoor;

    public ElevatorCar()
    {
        display=new ElevatorDisplay(currentFloor,elevatordirection);
        internalButtons= new InternalButtons();
        elevatorState = ElevatorState.IDLE;
        currentFloor=0;
        elevatordirection= Direction.UP;
        elevatorDoor= new ElevatorDoor();

    }

    public void showDisplay()
    {
        display.showDisplay();
    }

    public void pressButton(int destination)
    {
       internalButtons.pressButton(destination,this);
    }

    public void setDisplay()
    {
        this.display.setDisplay(currentFloor,elevatordirection);
    }

    boolean moveElevator(Direction dir, int destinationFloor)
    {
        int startFloor= currentFloor;

        if(dir== Direction.UP)
        {
            for(int i=startFloor;i<=destinationFloor;i++)
            {
                this.currentFloor=startFloor;
                showDisplay();
                setDisplay();
                if(i==destinationFloor)
                {
                    return true;
                }
            }
        }

        if(dir==Direction.DOWN)
        {
            for(int i=startFloor;i>= destinationFloor;i--)
            {
                this.currentFloor=startFloor;
                showDisplay();
                setDisplay();
                if(i==destinationFloor)
                {
                    return true;
                }
            }
        }
        return false;
    }
}
