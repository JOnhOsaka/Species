import java.util.Scanner;

public class Species
{
    private String name;
    private int population;
    private double growthRate;

    public Species()
    {
        name = "";
        population = 0;
        growthRate = 0.0;
    }

    public Species(String name, int population, double growthRate)
    {
        this.name = name;
        this.population = population;
        this.growthRate = growthRate;
    }

    public void setSpecies(String newName, int newPopulation, double newGrowthRate)
    {
        if (newName != null)
            name = newName;
        else
            name = "";
        population = newPopulation;
        growthRate = newGrowthRate;
    }

    public void readInput()
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter the species name:");
        name = keyboard.nextLine();
        System.out.println("Enter the population:");
        population = keyboard.nextInt();
        System.out.println("Enter the growth rate:");
        growthRate = keyboard.nextDouble();
    }

    public void writeOutput()
    {
        System.out.println("Name: " + name);
        System.out.println("Population: " + population);
        System.out.println("Growth rate: " + growthRate + "%");
    }

    public double predictPopulation(int years)
    {
        return population * Math.pow(1 + growthRate / 100.0, years);
    }

    public String getName()
    {
        return name;
    }

    public int getPopulation()
    {
        return population;
    }

    public double getGrowthRate()
    {
        return growthRate;
    }

    @Override
    public boolean equals(Object otherObject)
    {
        if (this == otherObject)
            return true;
        if (!(otherObject instanceof Species))
            return false;

        Species other = (Species) otherObject;
        return name.equals(other.name)
            && population == other.population
            && growthRate == other.growthRate;
    }

    @Override
    public String toString()
    {
        return "Species: " + name + ", population: " + population + ", growth rate: " + growthRate;
    }
}