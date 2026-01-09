package lotto.view

import lotto.enums.Wins
import lotto.model.Lotto
import java.util.SortedMap

object OutputView {
	
	const val STAT_PREFIX = "당첨 통계\n---"
	
	fun printError(errorMessage: String?) {
		println(errorMessage)
	}
	
	fun printReceipt(lottos: List<Lotto>) {
		println("${lottos.size}개를 구매했습니다.")
		lottos.forEach { lotto ->
			println(lotto.get())
		}
	}
	
	fun printWinNumbersMessage() {
		println(WINNING_NUMBER_MESSAGE)
	}
	
	fun printBonusNumberMessage() {
		println(BONUS_NUMBER_MESSAGE)
		
	}
	
	fun printStats(winStats: SortedMap<Wins, Int>, totalReturn: Double) {
		println(STAT_PREFIX)
		winStats.forEach { (key, value) ->
			if (key == Wins.SECOND) {
				println("${key.count}개 일치, 보너스 볼 일치 (${String.format("%,d", key.prize)}원) - ${value}개")
			}
			println("${key.count}개 일치 (${String.format("%,d", key.prize)}원) - ${value}개")
			
		}
		println("총 수익률은 ${totalReturn}%입니다.")
		
	}
	
}