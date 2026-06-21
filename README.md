# URL Response Checker

## Overview

URL Response Checker is a Java-based utility that verifies whether a website URL is reachable and returns its HTTP response status code.

## Features

* Checks website availability
* Retrieves HTTP status codes
* Handles unreachable URLs gracefully
* Uses Java HttpURLConnection
* Fast and lightweight

## Technologies Used

* Java
* HttpURLConnection API

## How It Works

1. Accepts a URL.
2. Sends an HTTP HEAD request.
3. Receives the server response.
4. Displays the HTTP status code.
5. Reports if the URL is unreachable.

## Example Output

For a valid URL:

URL is working. Status Code: 200

For an invalid URL:

URL is not reachable

## Author

E Haswanth
