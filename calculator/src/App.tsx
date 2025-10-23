import { useCallback, useEffect, useState } from 'react'

type Operator = '+' | '-' | '×' | '÷'

function formatNumber(value: number): string {
  const maxLength = 12
  const asString = value.toString()
  if (asString.replace('-', '').length <= maxLength) return asString
  return value.toExponential(6).replace(/\+?0*(?=e)/, '')
}

export default function App() {
  const [display, setDisplay] = useState<string>('0')
  const [previousValue, setPreviousValue] = useState<number | null>(null)
  const [operator, setOperator] = useState<Operator | null>(null)
  const [overwrite, setOverwrite] = useState<boolean>(true)


  const inputDigit = useCallback((digit: string) => {
    setDisplay((current) => {
      if (overwrite) {
        setOverwrite(false)
        return digit === '0' ? '0' : digit
      }
      if (current === '0') return digit
      return current + digit
    })
  }, [overwrite])

  const inputDecimal = useCallback(() => {
    setDisplay((current) => {
      if (overwrite) {
        setOverwrite(false)
        return '0.'
      }
      if (current.includes('.')) return current
      return current + '.'
    })
  }, [overwrite])

  const clearAll = useCallback(() => {
    setDisplay('0')
    setPreviousValue(null)
    setOperator(null)
    setOverwrite(true)
  }, [])

  const toggleSign = useCallback(() => {
    setDisplay((current) => {
      if (current === '0') return current
      return current.startsWith('-') ? current.slice(1) : '-' + current
    })
  }, [])

  const percent = useCallback(() => {
    setDisplay((current) => {
      const n = parseFloat(current)
      if (!Number.isFinite(n)) return current
      const result = n / 100
      setOverwrite(true)
      return formatNumber(result)
    })
  }, [])

  const compute = useCallback((a: number, b: number, op: Operator): number => {
    switch (op) {
      case '+':
        return a + b
      case '-':
        return a - b
      case '×':
        return a * b
      case '÷':
        return b === 0 ? NaN : a / b
    }
  }, [])

  const chooseOperator = useCallback((nextOp: Operator) => {
    const currentValue = parseFloat(display)
    if (previousValue === null) {
      setPreviousValue(currentValue)
    } else if (!overwrite && operator) {
      const result = compute(previousValue, currentValue, operator)
      setPreviousValue(result)
      setDisplay(formatNumber(result))
    }
    setOperator(nextOp)
    setOverwrite(true)
  }, [display, previousValue, operator, compute, overwrite])

  const equals = useCallback(() => {
    if (operator === null || previousValue === null) return
    const currentValue = parseFloat(display)
    const result = compute(previousValue, currentValue, operator)
    setDisplay(Number.isNaN(result) ? 'Error' : formatNumber(result))
    setPreviousValue(null)
    setOperator(null)
    setOverwrite(true)
  }, [display, operator, previousValue, compute])

  const backspace = useCallback(() => {
    setDisplay((current) => {
      if (overwrite) return current
      if (current.length <= 1 || (current.length === 2 && current.startsWith('-'))) {
        setOverwrite(true)
        return '0'
      }
      return current.slice(0, -1)
    })
  }, [overwrite])

  useEffect(() => {
    const onKeyDown = (e: KeyboardEvent) => {
      const { key } = e
      if (/^[0-9]$/.test(key)) {
        e.preventDefault()
        inputDigit(key)
        return
      }
      if (key === '.') {
        e.preventDefault()
        inputDecimal()
        return
      }
      if (key === 'Backspace') {
        e.preventDefault()
        backspace()
        return
      }
      if (key === 'Escape') {
        e.preventDefault()
        clearAll()
        return
      }
      if (key === '+' || key === '-') {
        e.preventDefault()
        chooseOperator(key as Operator)
        return
      }
      if (key === '*' || key.toLowerCase() === 'x') {
        e.preventDefault()
        chooseOperator('×')
        return
      }
      if (key === '/') {
        e.preventDefault()
        chooseOperator('÷')
        return
      }
      if (key === '=' || key === 'Enter') {
        e.preventDefault()
        equals()
        return
      }
      if (key === '%') {
        e.preventDefault()
        percent()
        return
      }
    }
    window.addEventListener('keydown', onKeyDown)
    return () => window.removeEventListener('keydown', onKeyDown)
  }, [inputDigit, inputDecimal, chooseOperator, equals, clearAll, backspace, percent])

  function Button({
    label,
    onClick,
    variant = 'default',
    span = 1,
    ariaLabel,
  }: {
    label: string
    onClick: () => void
    variant?: 'default' | 'operator' | 'equals' | 'utility'
    span?: 1 | 2
    ariaLabel?: string
  }) {
    const base =
      'h-14 rounded-2xl text-lg font-semibold focus:outline-none focus-visible:ring-2 ring-offset-2 ring-offset-transparent ring-white/50 transition active:scale-[0.98] select-none'
    const styles =
      variant === 'operator'
        ? 'bg-gradient-to-br from-amber-500 to-orange-600 text-white shadow-[inset_0_-8px_20px_rgba(0,0,0,.15)] hover:brightness-110'
        : variant === 'equals'
          ? 'bg-gradient-to-br from-violet-600 to-fuchsia-600 text-white shadow-[inset_0_-8px_20px_rgba(0,0,0,.18)] hover:brightness-110'
          : variant === 'utility'
            ? 'bg-white/10 text-slate-100 border border-white/10 hover:bg-white/20'
            : 'bg-white/5 text-slate-100 border border-white/10 hover:bg-white/15'

    return (
      <button
        type="button"
        aria-label={ariaLabel ?? label}
        onClick={onClick}
        className={`${base} ${styles} ${span === 2 ? 'col-span-2' : ''}`}
      >
        {label}
      </button>
    )
  }

  return (
    <div className="flex min-h-screen items-center justify-center p-6">
      <div className="w-full max-w-sm rounded-3xl border border-white/10 bg-white/10 p-5 shadow-2xl shadow-indigo-900/30 ring-1 ring-white/10 backdrop-blur-xl">
        <div className="mb-2 flex items-center justify-between text-xs text-white/70">
          <span className="font-semibold tracking-wider">Beautiful Calc</span>
          <span className="rounded-full bg-white/10 px-2 py-0.5">React</span>
        </div>

        <div className="mb-4 rounded-2xl bg-black/20 p-4 text-right">
          <div className="h-5 overflow-hidden text-sm text-white/60">
            {previousValue !== null && (
              <span className="tabular-nums">
                {formatNumber(previousValue)} {operator}
              </span>
            )}
          </div>
          <div className="tabular-nums mt-1 truncate text-5xl font-bold tracking-tight md:text-6xl" aria-live="polite">
            {display}
          </div>
        </div>

        <div className="grid grid-cols-4 gap-3">
          <Button label="AC" ariaLabel="All Clear" variant="utility" onClick={clearAll} />
          <Button label="±" ariaLabel="Toggle Sign" variant="utility" onClick={toggleSign} />
          <Button label="%" variant="utility" onClick={percent} />
          <Button label="÷" variant="operator" onClick={() => chooseOperator('÷')} />

          <Button label="7" onClick={() => inputDigit('7')} />
          <Button label="8" onClick={() => inputDigit('8')} />
          <Button label="9" onClick={() => inputDigit('9')} />
          <Button label="×" variant="operator" onClick={() => chooseOperator('×')} />

          <Button label="4" onClick={() => inputDigit('4')} />
          <Button label="5" onClick={() => inputDigit('5')} />
          <Button label="6" onClick={() => inputDigit('6')} />
          <Button label="−" ariaLabel="minus" variant="operator" onClick={() => chooseOperator('-')} />

          <Button label="1" onClick={() => inputDigit('1')} />
          <Button label="2" onClick={() => inputDigit('2')} />
          <Button label="3" onClick={() => inputDigit('3')} />
          <Button label="+" variant="operator" onClick={() => chooseOperator('+')} />

          <Button label="0" span={2} onClick={() => inputDigit('0')} />
          <Button label="." onClick={inputDecimal} />
          <Button label="=" variant="equals" onClick={equals} />
        </div>

        <div className="mt-4 text-center text-[10px] text-white/50">
          Tip: Use your keyboard (0-9, + - * /, =, Enter, Esc)
        </div>
      </div>
    </div>
  )
}
