class Solution:
    def smallestStringWithSwaps(self, s: str, pairs: list[list[int]]) -> str:
        roots = [(i) for i in range(len(s))]
        
        def find(i):
            if roots[i] != i:
                roots[i] = find(roots[i])
            return roots[i]

        def union(a, b):
            pa, pb = find(a), find(b)
            if pa != pb:
                roots[pb] = pa

        for (a, b) in pairs:
            union(a,b)

        word_map = defaultdict(list)

        for i in range(len(s)):
            key = find(i)
            word_map[key].append(s[i])
        
        for root in word_map:
            word_map[root] = sorted(word_map[root], reverse=True)
        
        res = []
        for i in range(len(s)):
            key = find(i)
            pop = word_map[key].pop()
            res.append(pop)
        
        return "".join(res)