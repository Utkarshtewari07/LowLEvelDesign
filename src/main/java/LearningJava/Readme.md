# Learning Java

## Notes

### 1.Variable Arguments 
        Some methods allow the caller to supply a variable number of 
        arguments. You have already seen such a method: printf. 
        For example, the calls

*__System.out.printf("%d", n);__*     
*__System.out.printf("%d %s", n, "widgets");__*
        
        both call the same method, even though one call has two arguments
        and the other has three.

        Let us define an average method that works the same
        way, so we can call average with as many arguments 
        as we like, for example, average(3,
        4.5, -5, 0). Declare a “varargs” parameter
        with ... after the type:

*__public static double average(double... values)__*

        The parameter is actually an array of type double. 
        When the method is called, an array is created and 
        filled with the arguments. In the method body,
        you use it as you would any other array.

````Java
public class VariableArguments(){
    public static double average(double... values)
    {
        double sum = 0;
        for (double v : values) sum += v;
        return values.length == 0 ? 0 : sum /
                values.length;
    }
}

````
