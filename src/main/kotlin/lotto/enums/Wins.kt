package lotto.enums

enum class Wins(val count: Int, val prize: Int) { // 등수
	FIFTH(3, 5000), // 5등
	FOURTH(4, 50000), // 4등
	THIRD(5, 1500000), // 3등
	SECOND(5, 30000000), // 2등
	FIRST(6, 2000000000); // 1등
	
}