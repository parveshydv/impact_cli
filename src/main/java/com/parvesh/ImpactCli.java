package com.parvesh;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(
        name = "impact",
        mixinStandardHelpOptions = true,
        version = "impact-cli 1.0",
        description = "A personalized Java CLI for impact.com."
)
public class ImpactCli implements Runnable {

    @Option(names = {"-n", "--name"}, description = "Print a personalized greeting.")
    private boolean name;

    @Override
    public void run() {
        System.out.println("""
██╗███╗   ███╗██████╗  █████╗  ██████╗████████╗
██║████╗ ████║██╔══██╗██╔══██╗██╔════╝╚══██╔══╝
██║██╔████╔██║██████╔╝███████║██║        ██║
██║██║╚██╔╝██║██╔═══╝ ██╔══██║██║        ██║
██║██║ ╚═╝ ██║██║     ██║  ██║╚██████╗   ██║
╚═╝╚═╝     ╚═╝╚═╝     ╚═╝  ╚═╝ ╚═════╝   ╚═╝

impact.com
""");

        if (name) {
            System.out.println("Built by Parvesh Yadav for the Java Software Engineer Co-op application.");
        }
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new ImpactCli()).execute(args);
        System.exit(exitCode);
    }
}
