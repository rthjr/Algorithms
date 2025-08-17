#include <iostream>

using namespace std;

int main()
{
    // todo set variable
    int i, trueValue;
    int array[10] = {1,2,3,4,3,6,7,8,9,2};
    int count = 0;

    // todo input value
    cout << "input the value: ";
    cin >> trueValue;

    // todo search true value all index
    for ( i = 0; i < 10; i++ )
    {
        if ( array [i] == trueValue )
        {
            count += 1;
        }
    }

    // todo result
    if ( !count )
    {
        cout << "Not found";
    }
    else
    {
        cout << "found"<< " " << count;
    }

    return 0;
}



















// #include<iostream>
// #include<vector>

// int main() {
//     int array[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 12, 4, 5, 6, 3};
//     int search_Value;
//     int length = sizeof(array) / sizeof(array[0]);

//     std::cout << "Input value to be searched: ";
//     std::cin >> search_Value;

//     std::vector<int> index;

//     for (int i = 0; i < length; i++) {
//         if (array[i] == search_Value) {
//             index.push_back(i);
//         }
//     }

//     if (index.empty()) {
//         std::cout << "No duplicated values found." << std::endl;
//     } else {
//         std::cout << "Duplicated values (" << search_Value << ") found at indices: ";
//         for (int index : index) {
//             std::cout << index << " ";
//         }
//         std::cout << std::endl;
//     }

//     return 0;
// }


