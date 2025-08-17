#include <iostream>

using namespace std;

int main()
{
    // todo set variable
    int trueValue = 10, i;
    int array[10] = {1,10,3,5,1,8,9,10};

    // todo loop until it meet trueValue
    for ( i = 0; i < 10; i++ )
    {
        if ( array [i] == trueValue )
        {
            break;
        }
    }

    // todo check 
    if ( i < 10 )
    {
        cout << "Found" << endl;
    }
    else
    {
        cout << "Not Found" << endl;
    }

    return 0;
}