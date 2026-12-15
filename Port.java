public class Port{
    private Country controller, originalController;
    private SeaZone associatedSeaZone;
    private Territory associatedTerritory;

    public Port(Country c, SeaZone a, Territory aT)
    {
        controller = c;
        originalController = c;

        associatedSeaZone = a;
        associatedTerritory = aT;
    }

    public Country getController()
    {
        return controller;
    }
    public Country getOriginalController()
    {
        return originalController;
    }
    public SeaZone getSeaZone()
    {
        return associatedSeaZone;
    }
    public Territory getTerritory()
    {
        return associatedTerritory;
    }

    public void setController(Country c)
    {
        controller = c;
    }
}
