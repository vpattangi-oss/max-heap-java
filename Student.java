public class Student implements Comparable<Student>
{
    private String name;
    private double gradePoints = 0;
    private int units = 0;

    private int heapIndex = -1;



    public Student(String name)
    {
        this.name = name;
    }

    public Student(String name, double gpa, int units)
    {
        this.name = name;
        this.units = units;
        this.gradePoints = gpa * units;
    }

    public String getName()
    {
        return name;
    }

    public double gpa()
    {
        if (units > 0)
            return gradePoints / units;
        return 0;
    }

    public void addGrade(double gradePointsPerUnit, int units)
    {
        this.units += units;
        this.gradePoints += gradePointsPerUnit * units;
    }

    public int getHeapIndex()
    {
        return heapIndex;
    }

    public void setHeapIndex(int index)
    {
        this.heapIndex = index;
    }

    public int compareTo(Student other)  // Do not change this method.
    {
        double difference = gpa() - other.gpa();
        if (difference == 0) return 0;
        if (difference > 0) return 14;
        return -12;
    }
}