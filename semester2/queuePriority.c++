/*
    empty();
    size();
    swap();
    emplace();
    push();
    pop();
    value_type 
*/

#include <iostream>
#include <queue>

using namespace std;

int main() {
    // creating a priority queue of integers
    priority_queue<int> pq;

    // checking if the priority queue is empty
    if (pq.empty()) {
        cout << "Priority queue is empty\n";
    } else {
        cout << "Priority queue is not empty\n";
    }

    // getting the size of the priority queue
    cout << "Size of priority queue: " << pq.size() << endl;

    // pushing elements into the priority queue
    pq.push(10);
    pq.push(30);
    pq.push(20);

    // swapping contents of two priority queues
    priority_queue<int> pq2;
    pq2.push(100);
    pq2.push(200);

    cout << "Before swapping:\n";
    cout << "pq:";
    while (!pq.empty()) {
        cout << ' ' << pq.top();
        pq.pop();
    }

    cout << "\npq2:";
    while (!pq2.empty()) {
        cout << ' ' << pq2.top();
        pq2.pop();
    }
    cout << endl;

    pq.push(1);
    pq.push(2);
    pq2.push(3);
    pq2.push(4);


    pq.swap(pq2);
    cout << "After swapping:\n";
    cout << "pq:";
    while (!pq.empty()) {
        cout << ' ' << pq.top();
        pq.pop();
    }
    cout << "\npq2:";
    while (!pq2.empty()) {
        cout << ' ' << pq2.top();
        pq2.pop();
    }
    cout << endl;

    // emplacing elements into the priority queue (add new element to the new the end of queue)
    pq.emplace(50);
    pq.emplace(40);

    // popping elements from the priority queue
    cout << "Popping elements from the priority queue: ";
    while (!pq.empty()) {
        cout << pq.top() << " ";
        pq.pop();
    }
    cout << endl;

    // getting the value type of the priority queue act as a parameter
    cout << "Value type of the priority queue: ";
    priority_queue<int>::value_type pq3;
    pq3 = 30;
    pq.push(pq3);
    cout << pq.top();

    return 0;
}
