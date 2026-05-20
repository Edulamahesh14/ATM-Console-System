package com.labtasks;

import java.util.Scanner;

public class TicTakToeTask {

	static char[][] board = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };

	static char currentPlayer = 'X';

	// Print board
	public static void printBoard() {

		System.out.println();

		for (int i = 0; i < 3; i++) {

			for (int j = 0; j < 3; j++) {

				System.out.print(" " + board[i][j] + " ");

				if (j < 2) {
					System.out.print("|");
				}
			}

			System.out.println();

			if (i < 2) {
				System.out.println("---|---|---");
			}
		}

		System.out.println();
	}

	// Place mark
	public static boolean placeMark(int row, int col) {

		if (board[row][col] == ' ') {

			board[row][col] = currentPlayer;
			return true;
		}

		return false;
	}

	// Check winner
	public static boolean checkWinner() {

		// Check rows
		for (int i = 0; i < 3; i++) {

			if (board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) {

				return true;
			}
		}

		// Check columns
		for (int i = 0; i < 3; i++) {

			if (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer) {

				return true;
			}
		}

		// Check diagonals
		if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) {

			return true;
		}

		if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer) {

			return true;
		}

		return false;
	}

	// Switch player
	public static void switchPlayer() {

		if (currentPlayer == 'X') {
			currentPlayer = 'O';
		} else {
			currentPlayer = 'X';
		}
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		boolean gameRunning = true;

		while (gameRunning) {

			printBoard();

			System.out.println("Player " + currentPlayer);

			System.out.print("Enter row (0-2): ");
			int row = sc.nextInt();

			System.out.print("Enter column (0-2): ");
			int col = sc.nextInt();

			// Validate
			if (row < 0 || row > 2 || col < 0 || col > 2) {

				System.out.println("Invalid position!");
				continue;
			}

			// Place mark
			if (!placeMark(row, col)) {

				System.out.println("Cell already filled!");
				continue;
			}

			// Check winner
			if (checkWinner()) {

				printBoard();

				System.out.println("Player " + currentPlayer + " Wins!");

				gameRunning = false;
			}

			else {
				switchPlayer();
			}
		}

		sc.close();
	}
}
