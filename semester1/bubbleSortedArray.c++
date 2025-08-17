// #include <iostream>
// using namespace std;

// // Function to sort from big to small
// void sorteStoB(int array[], int length) {

//     for (int i = 0; i < length; i++) {

//         for (int j = 0; j < length - i - 1; j++) {

//             // Sorting condition from big to small
//             if (array[j] < array[j + 1]) {

//                 // Swap elements
//                 int temp = array[j];
//                 array[j] = array[j + 1];
//                 array[j + 1] = temp;
//             }
//         }
//     }

//     cout << "\n\n" << "Sorted from big to small" << endl;

//     // To access each index and print
//     for (int i = 0; i < length; i++) {
//         cout << array[i] << " ";
//     }
// }

// // Function to sort from small to big
// void sorteBtoS(int array[], int length) {

//     for (int i = 0; i < length; i++) {

//         for (int j = 0; j < length - i - 1; j++) {
            
//             // Sorting condition from small to big
//             if (array[j] > array[j + 1]) {

//                 // Swap elements
//                 int temp = array[j];
//                 array[j] = array[j + 1];
//                 array[j + 1] = temp;
//             }
//         }
//     }

//     cout << "\n\n" << "Sorted from small to big" << endl;

//     // To access each index and print
//     for (int i = 0; i < length; i++) {
//         cout << array[i] << " ";
//     }
// }

// // Function to display all elements of the array before change
// void displayOriginalArray(int array[], int length) {
//     for (int i = 0; i < length; i++) {
//         cout << array[i] << " ";
//     }
//     cout << endl;
// }

// int main() {
//     int array[] = {2,3,4,5,1};
//     int length = sizeof(array) / sizeof(array[0]);

//     // Call the functions
//     displayOriginalArray(array, length);
//     sorteBtoS(array, length);
//     sorteStoB(array, length);

//     return 0;
// }



#include <iostream>

using namespace std;

int main() {
    int array[] = {5,1,2,3,5,12,3,2,1};
    int length = sizeof(array) / sizeof(array[0]);
    for (int i = 0; i < length; i++)
    {
        for(int j = 0; j < length - i; j++)
        {
            if(array[j + 1] < array[j]){
                int temp = array[j];
                array[j] = array[j + 1];
                array[j+ 1] = temp; 
            }
        }
    }

    for(int i = 0; i < length; i++){
        cout << array[i] << endl;
    }

    return 0;
}