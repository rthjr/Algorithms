// sort the data from big to small
#include <iostream>
using namespace std;        
int main()
{
    // todo set array data
    int array[] = {77,99,44,55,22}; 

    // todo define the length
    int length = sizeof(array) / sizeof(array[0]);
    int in, out;

        // todo out is dividing line
        for (out = 1; out < length; out++) 
        {
            // todo remove marked item
            double temp = array[out];     

            // todo start shifts at out
            in = out;  

            // todo until one is smaller,
            while (in > 0 && array[in - 1] >= temp) 
            {
                // todo shift item to right
                array[in] = array[in - 1]; 

                // todo go left one position
                --in;              
            }

            // todo insert marked item
            array[in] = temp;
        } 

        // todo print the result
        cout << "Result:";
        for(int i = 0; i < length; i++){
            cout << array[i] << " "; 
        }
}