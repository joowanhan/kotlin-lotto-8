package lotto.view
import camp.nextstep.edu.missionutils.Console.*

object InputView {
	const val ERROR_PREFIX = "[ERROR]"
	fun readAmount(): Int {
		var valid = false
		var amount = 0
		
		while (!valid) {
			val cost = readLine().toIntOrNull()
			try {
				  when {
					cost == null -> {
						throw IllegalArgumentException("구입금액은 숫자로만 이루어져야 합니다.")
					}
					cost % 1000 != 0 -> {
						throw IllegalArgumentException("구입금액은 1,000원으로 나누어 떨어져야 합니다.")
					}
					else -> {
						amount = cost / 1000
						valid = true
					}
				}
			}catch (e: IllegalArgumentException){
				println("$ERROR_PREFIX: ${e.message}: $cost")
				OutputView.printBuy()
			}
			
		}
		return amount
	}
	
	fun readWinNumbers():List<Int>{
		var valid = false
		var numbers = listOf<Int>()
		
		while (!valid) {
			val numbersTemp = readLine().split(",").map{
				it.toIntOrNull()
			}
			try {
				when {
					numbersTemp.size!=6 -> throw IllegalArgumentException("숫자 6개를 입력해야 합니다.")
					
					!numbersTemp.any { it in IntRange(1,45).map{numero -> numero }}-> {
						throw IllegalArgumentException("당첨번호는 1~45 사이의 숫자로만 이루어져야 합니다.")
					}
					
					else -> {
						numbers = numbersTemp as List<Int>
						valid = true
					}
				}
			}catch (e: IllegalArgumentException){
				println("$ERROR_PREFIX: ${e.message}: $numbersTemp")
				OutputView.printWinNumbersMessage()
			}
			
		}
		return numbers
	
	}
	
	fun readBonusNumber(winNumbers:List<Int>):Int{
		var valid = false
		var number = 0
		
		while (!valid) {
			val numberTemp = readLine().toIntOrNull()
			try {
				when {
					numberTemp == null-> IllegalArgumentException("보너스 숫자는 정수여야 합니다.")
					winNumbers.contains(numberTemp) -> throw IllegalArgumentException("보너스 번호는 당첨번호와 중복 될 수 없습니다.")
					else -> {
						number = numberTemp
						valid = true
					}
				}
			}catch (e: IllegalArgumentException){
				println("$ERROR_PREFIX: ${e.message}: $numberTemp")
				OutputView.printWinNumbersMessage()
			}
			
		}
		return number
	
	}
	
}