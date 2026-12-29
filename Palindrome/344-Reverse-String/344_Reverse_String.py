# Follow what we have in java"
def reverseString(self, s: list[str]) -> None:
        left = 0
        right = len(s) - 1
        while (left < right):
            temp = s[left]
            s[left] = s[right]
            s[right] = temp
            left += 1
            right -= 1

# Pythonic way: swap without temp
def reverseString(self, s: list[str]) -> None:
      left , right = 0 , len(s) - 1
      while left < right:
            s[left] , s[right] = s[right] , s[left]
            left += 1
            right -=1