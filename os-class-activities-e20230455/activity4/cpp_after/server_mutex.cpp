
#include <iostream>
#include <fstream>
#include <string>
#include <thread>
#include <mutex>
#include <chrono>
#include <sys/socket.h>
#include <netinet/in.h>
#include <unistd.h>

using namespace std;

mutex score_mutex;

int updateScore(const string& studentName) {
    // Lock the shared resource before updating the score
    lock_guard<mutex> lock(score_mutex);

    int score = 0;

    ifstream inFile("shared_score.txt");
    if (inFile.is_open()) {
        inFile >> score;
        inFile.close();
    }

    // Simulate processing time
    this_thread::sleep_for(chrono::milliseconds(200));

    score++;

    ofstream outFile("shared_score.txt");
    outFile << score;
    outFile.close();

    cout << studentName << " updated score to "
         << score << endl;

    return score;
}

void handleClient(int clientSocket) {
    char buffer[1024] = {0};

    int bytesRead = read(clientSocket, buffer, sizeof(buffer) - 1);

    if (bytesRead > 0) {
        string studentName(buffer, bytesRead);

        int score = updateScore(studentName);

        string response = "Score is now " + to_string(score);
        send(clientSocket, response.c_str(), response.length(), 0);
    }

    close(clientSocket);
}

int main() {
    int serverSocket = socket(AF_INET, SOCK_STREAM, 0);

    if (serverSocket < 0) {
        cerr << "Socket creation failed" << endl;
        return 1;
    }

    int opt = 1;
    setsockopt(serverSocket, SOL_SOCKET, SO_REUSEADDR,
               &opt, sizeof(opt));

    sockaddr_in serverAddress{};
    serverAddress.sin_family = AF_INET;
    serverAddress.sin_addr.s_addr = INADDR_ANY;
    serverAddress.sin_port = htons(9002);

    if (bind(serverSocket, (struct sockaddr*)&serverAddress,
             sizeof(serverAddress)) < 0) {
        cerr << "Bind failed" << endl;
        close(serverSocket);
        return 1;
    }

    if (listen(serverSocket, 10) < 0) {
        cerr << "Listen failed" << endl;
        close(serverSocket);
        return 1;
    }

    cout << "C++ mutex server running on port 9002" << endl;

    while (true) {
        int clientSocket = accept(serverSocket, nullptr, nullptr);

        if (clientSocket >= 0) {
            thread(handleClient, clientSocket).detach();
        }
    }

    close(serverSocket);
    return 0;
}
