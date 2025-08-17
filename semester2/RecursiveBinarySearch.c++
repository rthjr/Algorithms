#include <iostream>

using namespace std;


// binary search with recurive
int recFind (double key, int upper, int lower){
    
    // calculate the center of the data
    int curIn;
    curIn = (upper + lower) / 2;

    // condition when the guest is smaller or greater than the curIn vlaue
    // when the key vlaue is meet
    if(curIn == key){
        return curIn;
    }
    
    // check the lower and upper
    else if(lower > upper){
        return -1;
    }
    
    // add the recursive of both lest or more that key value  
    else{
        if(curIn < key){
            cout << curIn << endl;
            return recFind(key, upper, curIn += 1);
        }
        else{
            cout << curIn << endl;
            return recFind(key, curIn -= 1, lower);
        }
    }
}

int main(){
    double key = 27;
    int lower = 0;
    int upper = 100;


    double result = recFind(key, upper, lower);
    
    cout << result << endl;
    return 0;
}