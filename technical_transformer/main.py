# The main entry point for the Technical Transformer application.
# To run this file, execute `python -m technical_transformer.main` from the root directory.

from .parser.core_parser import parse_response_style

def main_loop():
    """
    Main function to run the Technical Transformer PoC in an interactive loop.
    """
    print("--- Technical Transformer PoC ---")
    print("This demonstrates the 'set_response_style' parser.")
    print("Enter a sentence like 'give me a short and detailed response in markdown'.")
    print("Type 'exit' or 'quit' to end.")
    print("-" * 30)

    while True:
        try:
            user_input = input("> ")
            if user_input.lower() in ["exit", "quit"]:
                print("Exiting...")
                break

            # In a real system, we would first determine which parser to use.
            # For this PoC, we only have one parser.
            parsed_command = parse_response_style(user_input)

            if parsed_command:
                print(">>> Parsed Command:")
                import json
                print(json.dumps(parsed_command, indent=2))
            else:
                print(">>> No command recognized.")

            print("-" * 10)

        except (EOFError, KeyboardInterrupt):
            print("\nExiting...")
            break

if __name__ == "__main__":
    main_loop()
