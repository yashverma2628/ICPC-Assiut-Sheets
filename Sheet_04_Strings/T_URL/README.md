<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/T">T. URL</a></h2>
<h3>Sheet #4 (Strings) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given a string $$$S$$$ that represents a <span class="tex-font-style-bf">URL</span> request. Print five lines contains the following format: "$$$X$$$: $$$Y$$$" where $$$X$$$ is the parameter and $$$Y$$$ is the parameter value.</p><p><span class="tex-font-style-bf">Note:</span> The parameters of the <span class="tex-font-style-bf">URL</span>: <span class="tex-font-style-bf">username</span>, <span class="tex-font-style-bf">pwd</span>, <span class="tex-font-style-bf">profile</span>, <span class="tex-font-style-bf">role</span> and <span class="tex-font-style-bf">key</span>.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>Only one line contains a string $$$S$$$ $$$(100 \le |S| \le 10^4)$$$ where |S| is the length of the string and it consists of <span class="tex-font-style-bf">uppercase</span> and <span class="tex-font-style-bf">lowercase</span> English letters, <span class="tex-font-style-bf">digits</span>, and <span class="tex-font-style-bf">special characters</span>.</p><p>The URL will be in the following format:</p><p>http://www.{word}.{word}/{word}/{word}?username={word}&amp;pwd={word}&amp;profile={word}&amp;role={word}&amp;key={word}</p><p><span class="tex-font-style-bf">It's guaranteed that all parameters will have a value</span>.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print <span class="tex-font-style-bf">5</span> lines that contain the answer required above.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
http://www.cleartrip.com/signin/service?username=test&amp;pwd=test&amp;profile=developer&amp;role=ELITE&amp;key=manager

<strong>Output:</strong>
username: test
pwd: test
profile: developer
role: ELITE
key: manager

</pre>

