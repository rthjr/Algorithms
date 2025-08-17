#include<iostream>
using namespace std;

int main(){
    int lower = 0;
    int upper = 100;
    int curIn;
    int guess = 99;
    while (true) 
    {
        curIn = (lower + upper)/2;
    	cout << curIn << endl;
        if(curIn == guess) {
            cout << "You got it corrently!" << endl;
            break;
        }
        else if(curIn < guess) {
            lower = curIn + 1;
        }
        else if(curIn > guess) {
            upper = curIn - 1;
        }
    }

    return 0;
    
}