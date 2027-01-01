<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/W">W. Encrypt &amp; Decrypt Message</a></h2>
<h3>Sheet #4 (Strings) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given a number $$$Q$$$ and a string $$$S$$$. If $$$Q$$$ is equal to <span class="tex-font-style-bf">1</span> then print $$$S$$$ after <span class="tex-font-style-bf">encrypting</span> it otherwise, print $$$S$$$ after <span class="tex-font-style-bf">decrypting</span> it.</p><p>Key = "PgEfTYaWGHjDAmxQqFLRpCJBownyUKZXkbvzIdshurMilNSVOtec#@_!=.+-*/".</p><p>Original = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".</p><p><span class="tex-font-style-bf">Note:</span> </p><ul> <li> In Encryption: For each letter $$$x$$$ in "<span class="tex-font-style-bf">Original</span>" replace it by the equivalent letter $$$y$$$ from "<span class="tex-font-style-bf">Key</span>"</li><li> In Decryption: For each letter $$$y$$$ in "<span class="tex-font-style-bf">Key</span>" replace it by the equivalent letter $$$x$$$ from "<span class="tex-font-style-bf">Original</span>".</li><li> Key and Original have the same length. </li></ul></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>The first line contains a number $$$Q$$$ $$$(1 \le Q \le 2)$$$.</p><p>The second line contains a string $$$S$$$ $$$( 1 \le |S| \le 10^5)$$$ where |S| is the length of the string and it consists of <span class="tex-font-style-bf">lowercase</span> and <span class="tex-font-style-bf">uppercase</span> English letters.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print the answer required above.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
1
Egypt

<strong>Output:</strong>
ZaoQR

</pre>

