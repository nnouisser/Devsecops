
package com.example.democyber;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemocyberApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemocyberApplication.class, args);
    }

    @GetMapping("/")
    public String hello() {
        return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Bravo Ouma</title>

                    <style>
                        * {
                            margin: 0;
                            padding: 0;
                            box-sizing: border-box;
                        }

                        body {
                            font-family: Arial, sans-serif;
                            min-height: 100vh;
                            display: flex;
                            justify-content: center;
                            align-items: center;
                            background: linear-gradient(135deg, #667eea, #764ba2, #f093fb);
                        }

                        .card {
                            background: white;
                            padding: 60px 80px;
                            border-radius: 25px;
                            text-align: center;
                            box-shadow: 0 20px 50px rgba(0,0,0,0.2);
                            animation: appear 1s ease;
                        }

                        .emoji {
                            font-size: 55px;
                            margin-bottom: 20px;
                        }

                        h1 {
                            font-size: 42px;
                            color: #764ba2;
                            margin-bottom: 15px;
                        }

                        p {
                            color: #777;
                            font-size: 17px;
                        }

                        .line {
                            width: 70px;
                            height: 5px;
                            background: #f093fb;
                            border-radius: 10px;
                            margin: 20px auto;
                        }

                        @keyframes appear {
                            from {
                                opacity: 0;
                                transform: translateY(30px);
                            }
                            to {
                                opacity: 1;
                                transform: translateY(0);
                            }
                        }
                    </style>
                </head>

                <body>
                    <div class="card">
                        <div class="emoji">🎉 ✨</div>
                        <h1>BRAVO OUMA!</h1>
                        <div class="line"></div>
                        <p>You did it! Keep ggg shining and never stop learning.</p>
                    </div>
                </body>
                </html>
                """;
    }
}
