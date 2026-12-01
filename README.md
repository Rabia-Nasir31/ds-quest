# DS Quest – put it on the web and on Google

DS Quest is one file (`index.html`) with no server and no database, so you can host it for free.

## 1. Publish it free with GitHub Pages (about 10 minutes)

1. Create a free account at https://github.com.
2. Click **New repository**. Name it `ds-quest`, set it to **Public**, and create it.
3. Click **Add file → Upload files** and upload `index.html`, `robots.txt` and `sitemap.xml`. Click **Commit changes**.
4. Open **Settings → Pages**. Under *Build and deployment*, choose **Deploy from a branch**, branch **main**, folder **/ (root)**, then **Save**.
5. After a minute or two your site is live at:
   `https://YOUR-USERNAME.github.io/ds-quest/`

Then edit `robots.txt` and `sitemap.xml` on GitHub and replace `YOUR-USERNAME` with your real GitHub username.

Also add this line inside `<head>` of `index.html`, just under the `<title>` line, using your real address:

```html
<link rel="canonical" href="https://YOUR-USERNAME.github.io/ds-quest/">
```

Other free hosts that work the same way: Netlify Drop (drag the folder onto app.netlify.com/drop), Cloudflare Pages, or Vercel.

## 2. Get it on Google (Google Search Console)

1. Go to https://search.google.com/search-console and sign in with your Google account.
2. Click **Add property**, choose **URL prefix**, and paste your site address.
3. Choose the **HTML tag** verification method. Google gives you a line like
   `<meta name="google-site-verification" content="...">`.
   Paste it into the `<head>` of `index.html` on GitHub, commit, wait a minute, then click **Verify**.
4. In the left menu open **Sitemaps**, enter `sitemap.xml`, and click **Submit**.
5. Open **URL inspection**, paste your home page address, and click **Request indexing**.

Google usually takes a few days to a few weeks to show a new site. Nobody can guarantee a ranking.

## 3. Help people find it

- The page already has a title, description, keywords and social-preview tags for search results.
- Also add the site to Bing Webmaster Tools (https://www.bing.com/webmasters); it can import your Google Search Console setup.
- Share the link where students are: your university group, LinkedIn, Reddit (r/learnjava, r/learnprogramming), Discord servers.
- A custom domain (for example `dsquest.dev`, about $10–15 per year) looks more professional. Connect it in **Settings → Pages → Custom domain**.

## 4. Updating the app later

Edit `index.html` on GitHub (or upload a new version). GitHub Pages republishes automatically within a minute or two.
