# Unit 4: Project 4 - Flixster Multiscreen

Submitted by: **[Kyndal Maclin]**

**Flixster Multiscreen** is an Android app that shows the top-rated movies from The Movie Database API in a poster grid. Tapping a movie opens a details screen with its backdrop, star rating, vote count, release date, language, and full overview.


## Required Features

The following **required** functionality is completed:

- [x] App displays a new view (poster grid) using a new API call (`top_rated` endpoint)
- [x] Tapping an item launches a new details screen using an Intent
- [x] Data for the selected item is passed from the list screen to the details screen
- [x] JSON is parsed with Kotlin Serialization
- [x] Details screen shows more information than the list item (rating, votes, release date, language, overview)

The following **stretch** functionality is implemented:

- [x] Up button on the details screen returns to the list
- [x] Grid adapts to orientation (2 columns portrait, 4 landscape)

> NOTE: Replace this file's checklist with the official Unit 4 Project README Template from CodePath, then tick the boxes that apply.

## Video Walkthrough

<img src='walkthrough.gif' title='Video Walkthrough' width='' alt='Video Walkthrough' />

GIF created with [LICEcap / Kap / ScreenToGif]

## Notes

- The API returns only partial image paths, so `https://image.tmdb.org/t/p/w500` is prepended before loading with Glide.
- `Movie` is both `@Serializable` (JSON parsing) and `@Parcelize` (passing through an Intent).

## License

    Copyright 2026 [YOUR NAME]

    Licensed under the Apache License, Version 2.0 (the "License");
    you may not use this file except in compliance with the License.
    You may obtain a copy of the License at

        http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software
    distributed under the License is distributed on an "AS IS" BASIS,
    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    See the License for the specific language governing permissions and
    limitations under the License.
