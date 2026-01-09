package lotto.model

import lotto.enums.Wins
import java.util.*
import kotlin.math.round

class Lotto(private val numbers: List<Int>) {
	
	init {
		require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
		require(numbers.any { it in IntRange(1, 45) }) {
			"[ERROR] 당첨번호는 1~45 사이의 숫자로만 이루어져야 합니다."
		}
		require(numbers.distinct().size == 6) { "[ERROR] 로또 번호는 중복되지 않는 6개의 숫자로 이루어져야 합니다." }
	}
	
	// TODO: 추가 기능 구현
	
	fun get(): List<Int> {
		return numbers
	}
	
	companion object {
		
		fun getStats(lottos: List<Lotto>, winNumbers: List<Int>, bonusNumber: Int): SortedMap<Wins, Int> {
			var winnings = mutableMapOf(
				Wins.FIRST to 0, Wins.SECOND to 0, Wins.THIRD to 0, Wins.FOURTH to 0, Wins.FIFTH to 0
			)
			lottos.forEach { lotto ->
				
				when (lotto.get().intersect(winNumbers).size) {
					3 -> winnings.merge(Wins.FIFTH, 1, Int::plus)
					4 -> winnings.merge(Wins.FOURTH, 1, Int::plus)
					
					5 -> {
						if (lotto.get().contains(bonusNumber)) winnings.merge(Wins.SECOND, 1, Int::plus)
						winnings.merge(Wins.THIRD, 1, Int::plus)
					}
					
					6 -> winnings.merge(Wins.FIRST, 1, Int::plus)
					
				}
				
			}
			return winnings.toSortedMap()
		}
		
		fun getTotalReturn(winStats: SortedMap<Wins, Int>, amount: Int): Double {
			var totalPrize = 0
			winStats.forEach { (key, value) ->
				totalPrize += key.prize * value
			}
			if (totalPrize == 0) return 0.0 // 총 당첨금액이 0원이면 0/0 -> NaN 발생 하므로 따로 분리
			val amountPrize = amount * 1000
			val totalReturn = (totalPrize.toDouble() / amountPrize) * 100 // 백분율을 위해 100을 곱함
			return round(totalReturn * 10) / 10 // 소수점 둘째자리에서 반올림
		}
		
	}
}