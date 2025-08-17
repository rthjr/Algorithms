/*
    doing queue using
    empty();
    size();
    swap();
    emplace();
    front();
    back();
    push();
    pop();
*/

#include <iostream>
#include <queue>

using namespace std;

int main()
{
    // create queue
    queue<int> queue1;

    // to add the element use push()
    queue1.push(1);
    queue1.push(2);
    queue1.push(3);
    queue1.push(4);
    queue1.push(5);

    // to check the size use size(), check the element
    cout << "Get the first element : " << queue1.front() << endl;
    cout << "Get the last element : " << queue1.back() << endl;
    cout << "check the size : " << queue1.size() << endl
         << endl;

    // to delete the element use pop() and check empty and  check the element
    if (!queue1.empty())
    {
        queue1.pop();
    }
    cout << "After delete" << endl;
    cout << "Get the first element : " << queue1.front() << endl;
    cout << "Get the last element : " << queue1.back() << endl;
    cout << "The size become : " << queue1.size() << endl;

    // to exchange the element use swap()
    queue<int> queue2;
    queue2.push(6);
    queue2.push(7);
    queue2.push(8);
    queue2.push(9);

    queue1.swap(queue2);

    // Print elements after swap
    cout << endl
         << "After swap: ";
    while (!queue1.empty())
    {
        cout << queue1.front() << " ";
        queue1.pop();
    }
    cout << endl;

    // to add the new element
    queue2.emplace(10);
    cout << endl
         << "After add: ";
    while (!queue2.empty())
    {
        cout << queue2.front() << " ";
        queue2.pop();
    }
    cout << endl;

    return 0;
}
