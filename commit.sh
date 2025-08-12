#!/bin/bash

fullBranchName=$(git rev-parse --abbrev-ref HEAD)
if [[ $fullBranchName == "master" || $fullBranchName == "desenv" || $fullBranchName == "homolog" || $fullBranchName == "production" ]]; then
    type=$fullBranchName
    identify=$fullBranchName
else
    output=$(git rev-parse --abbrev-ref HEAD | grep -E "(\w+)?\/?(\w+-[0-9]{1,5}|[a-zA-Z\-_]+)\s+?\n?")

    regex_pattern="(\w+)?\/?(\w+-[0-9]{1,5}|[a-zA-Z\-_]+)\s+?\n?"

    if [[ $output =~ $regex_pattern ]]; then
        type="${BASH_REMATCH[1]}"
        identify="${BASH_REMATCH[2]}"
    fi

    if [ -z "$identify" ]; then
        read -p "Informe o codigo da tarefa: " identify
    fi
fi

#echo "Commit on branch: $fullBranchName"
echo "Tipo de alteração:"
echo "1 - Feature"
echo "2 - Bugfix"
echo "3 - Hotfix"
read -p "Escolha o tipo de alteração (1-3): " option

if [[ $option =~ ^[1-4]$ ]]; then
    case $option in
        1)
            choice="⚙"
            ;;
        2)
            choice="🐛"
            ;;
        3)
            choice="🔥"
            ;;
    esac
else
    echo "Opção Inválida."
    exit 1
fi

read -p "Digite o módulo que está sendo alterado: " module
read -p "Digite a mensagem de commit: " message

commitMessage="";
if [ -z "$module" ]; then
    commitMessage="(#$identify)[$choice] $message"
else
    commitMessage="(#$identify)[$choice][$module] $message"
fi

git add .
git commit -m "$commitMessage"
#echo "$commitMessage"#!/bin/bash
