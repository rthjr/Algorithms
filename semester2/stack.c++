
/*
 use the build-in method
    pop();
    top();
    empty();
    PUSH();
    size();
*/


#include <iostream>
#include <stack>

using namespace std;

int main()
{
    stack<int> thestack;

    // use push to add more data
    thestack.push(1);
    thestack.push(2);
    thestack.push(3);
    thestack.push(4);
    thestack.push(5);

    // use top the peak the last element in stack and check the size
    cout << "Before remove : " << thestack.top() << " with the size of : " << thestack.size() << endl;

    // to remove the top using pop method
    if(!thestack.empty()){
        thestack.pop();
        thestack.pop();
    }

    // after remove check the top and check the size
    cout << "After remove : " << thestack.top() << " with the size of : " << thestack.size() ;

    return 0;
}