import java.util.ArrayList;
import java.util.Collection;

public class MaxHeap
{
    private ArrayList<Student> students;

    public MaxHeap(int capacity)
    {
        students = new ArrayList<Student>(capacity);
    }

    public MaxHeap(Collection<Student> collection)
    {
        students = new ArrayList<Student>();

        for (Student s : collection)
        {
            insert(s);
        }
    }

    public Student getMax()
    {
        if(size() < 1)
        {
            throw new IndexOutOfBoundsException("No maximum value:  the heap is empty.");
        }
        return students.get(0);
    }

    public Student extractMax()
    {
        Student max = getMax();

        swap(0, size() - 1);

        students.remove(size() - 1);
        max.setHeapIndex(-1);

        if (size() > 0)
        {
            maxHeapify(0);
        }

        return max;
    }

    public int size()
    {
        return students.size();
    }

    private void moveUp(int index)
    {
        while (index > 0 &&
                students.get(index).compareTo(students.get(parent(index))) > 0)
        {
            swap(index, parent(index));
            index = parent(index);
        }
    }

    public void insert(Student elt)
    {
        students.add(elt);
        int index = size() - 1;
        elt.setHeapIndex(index);
        moveUp(index);
    }

    public void addGrade(Student elt, double gradePointsPerUnit, int units)
    {
        int index = elt.getHeapIndex();

        if (index < 0 || index >= size())
        {
            return;
        }

        elt.addGrade(gradePointsPerUnit, units);

        if (index > 0 &&
                students.get(index).compareTo(students.get(parent(index))) > 0)
        {
            moveUp(index);
        }
        else
        {
            maxHeapify(index);
        }
    }

    private int parent(int index)
    {
        return (index - 1)/2;
    }

    private int left(int index)
    {
        return 2 * index + 1;
    }

    private int right(int index)
    {
        return 2 * index + 2;
    }

    private void swap(int i, int j)
    {
        Student temp = students.get(i);
        students.set(i, students.get(j));
        students.set(j, temp);

        students.get(i).setHeapIndex(i);
        students.get(j).setHeapIndex(j);
    }

    private void maxHeapify(int index)
    {
        int left = left(index);
        int right = right(index);
        int largest = index;

        if (left < size() &&
                students.get(left).compareTo(students.get(largest)) > 0)
        {
            largest = left;
        }

        if (right < size() &&
                students.get(right).compareTo(students.get(largest)) > 0)
        {
            largest = right;
        }

        if (largest != index)
        {
            swap(index, largest);
            maxHeapify(largest);
        }
    }
}