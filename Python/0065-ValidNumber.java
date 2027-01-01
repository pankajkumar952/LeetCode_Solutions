class Solution:
    def isNumber(self, s: str) -> bool:
        digit = False
        dot = False
        exponent = False

        for i, ch in enumerate(s):

            if ch.isdigit():
                digit = True

            elif ch in '+-':
                if i > 0 and s[i - 1] not in 'eE':
                    return False
                digit = False

            elif ch == '.':
                if dot or exponent:
                    return False
                dot = True

            elif ch in 'eE':
                if exponent or not digit:
                    return False
                exponent = True
                digit = False

            else:
                return False

        return digit
