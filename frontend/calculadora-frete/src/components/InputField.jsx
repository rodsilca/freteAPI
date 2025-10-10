import React from "react"

export default function InputField({label,type = "text", value, onChange}){
    return(
        <div className="flex flex-col mb-4">
            <label className="text-sm text-gray-600 mb-1">{label}</label>
            <input
                type={type}
                value={value}
                onChange={onChange}
                className="border border-gray-300 rounded-lg p-2 focus:ring focus:ring-blue-300"
            />
        </div>
    );
}