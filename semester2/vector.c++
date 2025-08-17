#include <iostream>
#include <vector>

int main()
{
    // Creating a vector
    std::vector<int> vec = {1, 2, 3, 4, 5};

    // Iterator functions
    // begin() - Returns an iterator pointing to the first element in the vector
    // pointing to the first element of vec
    std::vector<int>::iterator it_begin = vec.begin();
    std::cout << *it_begin << std::endl;

    // end() - Returns an iterator pointing to the theoretical element that follows the last element in the vector
    std::vector<int>::iterator it_end = vec.end();

    // rbegin() - Returns a reverse iterator pointing to the last element in the vector (reverse beginning)
    std::vector<int>::reverse_iterator rit_begin = vec.rbegin();
    std::cout << *rit_begin << std::endl;

    // rend() - Returns a reverse iterator pointing to the theoretical element preceding the first element in the vector (reverse end)
    std::vector<int>::reverse_iterator rit_end = vec.rend();

    // Capacity functions
    // size() - Returns the number of elements in the vector
    std::cout << "Size: " << vec.size() << std::endl;

    // max_size() - Returns the maximum number of elements that the vector can hold
    std::cout << "Maximum Size: " << vec.max_size() << std::endl;

    // capacity() - Returns the size of the storage space currently allocated to the vector
    std::cout << "Capacity: " << vec.capacity() << std::endl;

    // resize(n) - Resizes the container so that it contains ‘n’ elements
    vec.resize(7); // Resizing to 7 elements
    std::cout << "Size after resizing: " << vec.size() << std::endl;

    // empty() - Returns whether the container is empty
    std::cout << "Is empty: " << (vec.empty() ? "Yes" : "No") << std::endl;

    return 0;
}
