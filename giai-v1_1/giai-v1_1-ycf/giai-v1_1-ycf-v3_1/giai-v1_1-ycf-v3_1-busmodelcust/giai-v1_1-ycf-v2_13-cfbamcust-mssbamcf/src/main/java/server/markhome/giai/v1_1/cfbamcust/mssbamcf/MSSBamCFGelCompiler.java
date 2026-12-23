/*
 *	server.markhome.giai.v1_1.ycf.v3_1.busmodelcust.mssbamcf - MSS Code Factory 2.13 Custom Business Application GenKb Expansion Implementations And Engine
 *
 *	server.markhome.giai.v1_1.ycf.v3_1.busmodelcust.mssbamcf - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Custom Business Application Model Code Fractal Implementation
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 3.1 Custom Business Application Model Code Fractal Implementation source code components are Licensed under the GiAI Ethical General Public License,
 *	Version 1.1 or later, or under a GiAI Ethical Commercial License purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arranging payment using Canadian legal currency transfer facilities, and receiving your customized Commercial License
 *	granting permission to extend and enhance the licensed code.  The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Custom Business Application Model Code Fractal Implementation is an "ethical" project because all of the source code requires that users, developers,
 *	integrators, or distributors of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme
 *	Court of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
 *	interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make
 *	political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody
 *	who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the
 *	GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights.
 *	Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.busmodelcust.mssbamcf;

import java.util.ArrayList;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsecobj.icfsectenantobj;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.msscf.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkbobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbamobj.*;

public class MSSBamCFGelCompiler
extends MssCFGelCompiler
{
	public final static String	_BUILTIN_PROJECTNAME = "ProjectName";
	public final static String _BUILTIN_JAVAPACKAGE = "JavaPackage";
	public final static String _BUILTIN_JAVADEFPACKAGE = "JavaDefPackage";
	public final static String _BUILTIN_GENPACKAGE = "GenPackage";
	public final static String	_BUILTIN_GENBASEPACKAGE = "GenBasePackage";
	public final static String	_BUILTIN_GENFULLPACKAGE = "GenFullPackage";
	public final static String _BUILTIN_GENPACKAGEDIR = "GenPackageDir";
	public final static String	_BUILTIN_GENPACKAGEFULLDIR = "GenPackageFullDir";
	public final static String _BUILTIN_CODEFACTORYVERSION = "CodeFactoryVersion";
	public final static String _BUILTIN_SCHEMAHOSTNAME = "SchemaHostName";
	public final static String _BUILTIN_SCHEMATWEAK = "schematweak";
	public final static String _BUILTIN_TABLETWEAK = "tabletweak";
	public final static String _BUILTIN_INDEXTWEAK = "indextweak";
	protected static String codeFactoryVersion = MSSBamCFEngine.LinkVersion;

	/**
	 *	Construct an instance.  Only invoked to create binding entries.
	 */
	public MSSBamCFGelCompiler( MSSBamCFEngine engine )	{
		super( engine );
	}

	public static void setCodeFactoryVersion( String value ) {
		final String S_ProcName = "setCodeFactoryVersion";
		if( ( value == null ) || ( value.length() <= 0 ) ) {
			throw new CFLibEmptyArgumentException( MSSBamCFGelCompiler.class,
				S_ProcName,
				1,
				"value" );
		}
		codeFactoryVersion = new String( value );
	}

	public static String getCodeFactoryVersion() {
		return( codeFactoryVersion );
	}

	protected class MssCFBuiltinCodeFactoryVersion
	extends CFGenKbGelBuiltinObj
	{
		public MssCFBuiltinCodeFactoryVersion( ICFGenKbSchemaObj schemaObj ) {
			super( schemaObj );
		}

		public String expand( MssCFGenContext genContext ) {
			String retval = MSSBamCFGelCompiler.getCodeFactoryVersion();
			return retval;
		}
	}

	protected class MssCFBuiltinProjectName
	extends CFGenKbGelBuiltinObj
	{
		public MssCFBuiltinProjectName( ICFGenKbSchemaObj schemaObj ) {
			super( schemaObj );
		}

		public String expand( MssCFGenContext genContext ) {
			String retval = null;
			ICFLibAnyObj anobj = genContext.getGenDef();
			ICFBamSchemaDefObj schema = MSSBamCFAnyObj.getSchema( anobj );
			ICFLibAnyObj project = MSSBamCFAnyObj.getProject( schema );
			if( ( project != null ) && ( project instanceof ICFBamTopProjectObj ) ) {
				retval = project.getObjName();
			}
			else if( ( project != null ) && ( project instanceof ICFBamSubProjectObj ) ) {
				retval = project.getObjName();
			}
			else {
				retval = schema.getObjName();
			}
			return retval;
		}
	}

	protected class MssCFBuiltinDefProjectName
	extends CFGenKbGelBuiltinObj
	{
		public MssCFBuiltinDefProjectName( ICFGenKbSchemaObj schemaObj ) {
			super( schemaObj );
		}

		public String expand( MssCFGenContext genContext ) {
			String retval = null;
			ICFLibAnyObj anobj = genContext.getGenDef();
			ICFLibAnyObj project = MSSBamCFAnyObj.getDefProject( anobj );
			if( ( project != null ) && ( project instanceof ICFBamTopProjectObj ) ) {
				retval = project.getObjName();
			}
			else if( ( project != null ) && ( project instanceof ICFBamSubProjectObj ) ) {
				retval = project.getObjName();
			}
			return retval;
		}
	}

	protected class MssCFBuiltinJavaDefPackage
	extends CFGenKbGelBuiltinObj
	{
		public MssCFBuiltinJavaDefPackage( ICFGenKbSchemaObj schemaObj ) {
			super( schemaObj );
		}

		public String expand( MssCFGenContext genContext ) {
			String ret = null;
			ICFLibAnyObj genObj;
			MssCFGenContext fileContext = genContext.getGenFileContext();
			if( fileContext != null) {
				genObj = (ICFLibAnyObj)(fileContext.getGenDef());
			}
			else {
				genObj = (ICFLibAnyObj)genContext.getGenDef();
			}

			if (genObj != null) {
				ICFLibAnyObj projectDef = MSSBamCFAnyObj.getDefProject(genObj);
				if (projectDef != null) {
					String projectDotName = MSSBamCFAnyObj.getModelName(projectDef);
					String versionString = MSSBamCFAnyObj.getVersionString(genObj);
					if ((versionString != null) && (versionString.length() > 0)) {
						switch (versionString.charAt(0)) {
							case '0':
								ret = projectDotName + ".v" + versionString.replace('-', '_');
								break;
							case '1':
								ret = projectDotName + ".v" + versionString.replace('-', '_');
								break;
							case '2':
								ret = projectDotName + ".v" + versionString.replace('-', '_');
								break;
							case '3':
								ret = projectDotName + ".v" + versionString.replace('-', '_');
								break;
							case '4':
								ret = projectDotName + ".v" + versionString.replace('-', '_');
								break;
							case '5':
								ret = projectDotName + ".v" + versionString.replace('-', '_');
								break;
							case '6':
								ret = projectDotName + ".v" + versionString.replace('-', '_');
								break;
							case '7':
								ret = projectDotName + ".v" + versionString.replace('-', '_');
								break;
							case '8':
								ret = projectDotName + ".v" + versionString.replace('-', '_');
								break;
							case '9':
								ret = projectDotName + ".v" + versionString.replace('-', '_');
								break;
							default:
								ret = projectDotName + "." + versionString.replace('-', '_');
								break;
						}
					}
					else {
						ret = projectDotName;
					}
				}
			}
			return( ret );
		}
	}

	protected class MssCFBuiltinJavaPackage
	extends CFGenKbGelBuiltinObj
	{
		public MssCFBuiltinJavaPackage( ICFGenKbSchemaObj schemaObj ) {
			super( schemaObj );
		}

		public String expand( MssCFGenContext genContext ) {
			ICFBamSchemaDefObj manufacturingSchema = MSSBamCFGenContext.getManufacturingSchema();
			ICFBamMinorVersionObj minorVersion = null;
			ICFBamMajorVersionObj majorVersion = null;
			ICFBamSubProjectObj subProject = null;
			ICFBamTopProjectObj topProject = null;
			ICFBamTopDomainObj topDomain = null;
			ICFBamTldObj tld = null;

			String ret = null;
			ICFLibAnyObj scopeDef = manufacturingSchema.getObjScope();
			while (scopeDef != null) {
				if (scopeDef instanceof ICFBamMajorVersionObj) {
					if (majorVersion == null) {
						majorVersion = (ICFBamMajorVersionObj)scopeDef;
					}
					else {
						throw new CFLibRuntimeException("MssCFBuiltinJavaPackage.expand() - Found multiple major version objects in scope chain.");
					}
					scopeDef = scopeDef.getObjScope();
				}
				else if (scopeDef instanceof ICFBamMinorVersionObj) {
					if (minorVersion == null) {
						minorVersion = (ICFBamMinorVersionObj)scopeDef;
					}
					else {
						throw new CFLibRuntimeException("MssCFBuiltinJavaPackage.expand() - Found multiple minor version objects in scope chain.");
					}
					scopeDef = scopeDef.getObjScope();
				}
				else if (scopeDef instanceof ICFBamSubProjectObj) {
					if (subProject == null) {
						subProject = (ICFBamSubProjectObj)scopeDef;
					}
					else {
						throw new CFLibRuntimeException("MssCFBuiltinJavaPackage.expand() - Found multiple sub-project objects in scope chain.");
					}
					scopeDef = scopeDef.getObjScope();
				}
				else if (scopeDef instanceof ICFBamTopProjectObj) {
					if (topProject == null) {
						topProject = (ICFBamTopProjectObj)scopeDef;
					}
					else {
						throw new CFLibRuntimeException("MssCFBuiltinJavaPackage.expand() - Found multiple top-project objects in scope chain.");
					}
					scopeDef = scopeDef.getObjScope();
				}
				else if (scopeDef instanceof ICFBamTopDomainObj) {
					if (topDomain == null) {
						topDomain = (ICFBamTopDomainObj)scopeDef;
					}
					else {
						throw new CFLibRuntimeException("MssCFBuiltinJavaPackage.expand() - Found multiple top-domain objects in scope chain.");
					}
					scopeDef = scopeDef.getObjScope();
				}
				else if (scopeDef instanceof ICFBamTldObj) {
					if (tld == null) {
						tld = (ICFBamTldObj)scopeDef;
					}
					else {
						throw new CFLibRuntimeException("MssCFBuiltinJavaPackage.expand() - Found multiple TLD objects in scope chain.");
					}
					scopeDef = null;
				}
				else if (scopeDef instanceof ICFSecTenantObj) {
					scopeDef = null;
				}
			}
			if (tld == null) {
				throw new CFLibRuntimeException("MssCFBuiltinJavaPackage.expand() - Failed to find TLD object in scope chain.");
			}
			if (topDomain == null) {
				throw new CFLibRuntimeException("MssCFBuiltinJavaPackage.expand() - Failed to find top-domain object in scope chain.");
			}
			String versionString;
			if (majorVersion != null) {
				if (minorVersion != null) {
					versionString = ".v" + majorVersion.getObjName().toLowerCase() + "_" + minorVersion.getObjName().toLowerCase();
				}
				else {
					versionString = ".v" + majorVersion.getObjName().toLowerCase();
				}
			}
			else {
				versionString = "";
			}
			if (topProject != null) {
				if (subProject != null) {
					ret = tld.getObjName().toLowerCase() + "." + topDomain.getObjName().toLowerCase() + "." + topProject.getObjName().toLowerCase() + versionString + "." + subProject.getObjName().toLowerCase();
				}
				else {
					ret = tld.getObjName().toLowerCase() + "." + topDomain.getObjName().toLowerCase() + "." + topProject.getObjName().toLowerCase() + versionString;
				}
			}
			else {
				ret = tld.getObjName().toLowerCase() + "." + topDomain.getObjName().toLowerCase() + versionString;
			}
			return( ret );
		}
	}

	protected class MssCFBuiltinGenPackage
	extends CFGenKbGelBuiltinObj
	{
		public MssCFBuiltinGenPackage( ICFGenKbSchemaObj schemaObj ) {
			super( schemaObj );
		}

		public String expand( MssCFGenContext genContext ) {
			String ret = null;
			MssCFGenContext fileContext = genContext.getGenFileContext();
			if( fileContext != null ) {
				ICFLibAnyObj tmp = (ICFLibAnyObj)(fileContext.getGenDef());
				if( tmp != null ) {
					ICFLibAnyObj pkg = MSSBamCFAnyObj.getPackage(tmp);
					if( pkg != null ) {
						ret = MSSBamCFAnyObj.getModelName( pkg );
					}
				}
			}
			return( ret );
		}
	}

	protected class MssCFBuiltinGenBasePackage
	extends CFGenKbGelBuiltinObj
	{
		public MssCFBuiltinGenBasePackage( ICFGenKbSchemaObj schemaObj ) {
			super( schemaObj );
		}

		public String expand( MssCFGenContext genContext ) {
			String ret = null;
			MssCFGenContext fileContext = genContext.getGenFileContext();
			if( fileContext != null ) {
				ICFLibAnyObj tmp = (ICFLibAnyObj)(fileContext.getGenDef());
				if( tmp != null ) {
					ICFLibAnyObj pkg = MSSBamCFAnyObj.getPackage(tmp);
					if( pkg != null ) {
						String pkgName = MSSBamCFAnyObj.getModelName( pkg );
						if( pkgName != null ) {
							String basePackageName = genContext.getGenBasePackageName();
							if( ( basePackageName != null ) && ( basePackageName.length() > 0 ) ) {
								ret = pkgName + "." + basePackageName;
							}
							else {
								ret = pkgName;
							}
						}
					}
				}
			}
			return( ret );
		}
	}

	protected class MssCFBuiltinGenFullPackage
	extends CFGenKbGelBuiltinObj
	{
		public MssCFBuiltinGenFullPackage( ICFGenKbSchemaObj schemaObj ) {
			super( schemaObj );
		}

		public String expand( MssCFGenContext genContext ) {
			final String S_ProcName = "MssCFBuiltingGenFullPackage.expand() ";
			String ret = null;
			ICFLibAnyObj genDef;
			MssCFGenContext fileContext = genContext.getGenFileContext();
			if( fileContext != null ) {
				genDef = (ICFLibAnyObj)(fileContext.getGenDef());
			}
			else {
				genDef = (ICFLibAnyObj)genContext.getGenDef();
			}
			ICFLibAnyObj pkg = MSSBamCFAnyObj.getPackage(genDef);
			if( pkg != null ) {
				String pkgName = MSSBamCFAnyObj.getFullName( pkg );
				if( pkgName == null ) {
					throw new RuntimeException( S_ProcName +  "GetFullName() returned null" );
				}
				String basePackageName = genContext.getGenBasePackageName();
				if( basePackageName != null ) {
					String subPackageName = genContext.getGenSubPackageName();
					if( ( subPackageName != null ) && ( subPackageName.length() > 0 ) ) {
						ret = pkgName + "." + basePackageName + "." + subPackageName;
					}
					else {
						ret = pkgName + "." + basePackageName;
					}
				}
				else {
					ret = pkgName;
				}
			}
			return( ret );
		}
	}

	protected class MssCFBuiltinGenPackageDir
	extends CFGenKbGelBuiltinObj
	{
		public MssCFBuiltinGenPackageDir( ICFGenKbSchemaObj schemaObj ) {
			super( schemaObj );
		}

		public String expand( MssCFGenContext genContext ) {
			String ret = null;
			MssCFGenContext fileContext = genContext.getGenFileContext();
			if( fileContext != null ) {
				String basePackageName = genContext.getGenBasePackageName();
				if( ( basePackageName != null ) && ( basePackageName.length() > 0 ) ) {
					String subPackageName = genContext.getGenSubPackageName();
					if( ( subPackageName != null ) && ( subPackageName.length() > 0 ) ) {
						String sourceBundle = genContext.getSourceBundle();
						if( ( sourceBundle != null ) && ( sourceBundle.length() > 0 ) ) {
							String unmassaged = sourceBundle + "." + basePackageName + "." + subPackageName;
							ret = unmassaged.replace( '.', '/' );
						}
						else {
							String unmassaged = basePackageName + "." + subPackageName;
							ret = unmassaged.replace( '.', '/' );
						}
					}
					else {
						String sourceBundle = genContext.getSourceBundle();
						if( ( sourceBundle != null ) && ( sourceBundle.length() > 0 ) ) {
							String unmassaged = sourceBundle + "." + basePackageName;
							ret = unmassaged.replace( '.', '/' );
						}
						else {
							String unmassaged = basePackageName;
							ret = unmassaged.replace( '.', '/' );
						}
					}
				}
				else {
					ret = "";
				}
			}
			return( ret );
		}
	}

	protected class MssCFBuiltinGenPackageFullDir
	extends CFGenKbGelBuiltinObj
	{
		public MssCFBuiltinGenPackageFullDir( ICFGenKbSchemaObj schemaObj ) {
			super( schemaObj );
		}

		public String expand( MssCFGenContext genContext ) {
			String ret = null;
			MssCFGenContext fileContext = genContext.getGenFileContext();
			if( fileContext != null ) {
				ICFLibAnyObj tmp = (ICFLibAnyObj)(fileContext.getGenDef());
				if( tmp != null ) {
					ICFLibAnyObj pkg = MSSBamCFAnyObj.getPackage(tmp);
					if( pkg != null ) {
						String pkgDir = MSSBamCFAnyObj.getModelName( pkg );
						if( pkgDir != null ) {
							if( tmp instanceof ICFBamSchemaObj ) {
								String		schemaPkg = ret + "." + tmp.getObjName().toLowerCase();
								pkgDir = schemaPkg;
							}

							String fileSep = "/";
							String rootGenDir = genContext.getRootGenDir();
							if( rootGenDir != null ) {
								if( fileSep.length() == 1 ) {
									String str =  rootGenDir + '/' + pkgDir;
									ret = str.replace( '/', fileSep.charAt( 0 ) );
								}
								else {
									ret =  rootGenDir + '/' + pkgDir;
								}
							}
							else {
								if( fileSep.length() == 1 ) {
									ret = pkgDir.replace( '/', fileSep.charAt( 0 ) );
								}
								else {
									ret =  rootGenDir + '/' + pkgDir;
								}
							}
						}
					}
				}
			}
			return( ret );
		}
	}

	protected class MssCFBuiltinSchemaHostName
	extends CFGenKbGelBuiltinObj
	{
		public MssCFBuiltinSchemaHostName( ICFGenKbSchemaObj schemaObj ) {
			super( schemaObj );
		}

		public String expand( MssCFGenContext genContext ) {
			String ret = null;
//			MssCFGenContext fileContext = genContext.getGenFileContext();
//			if( fileContext != null ) {
				ICFLibAnyObj tmp = (ICFLibAnyObj)(genContext.getGenDef());
				if( tmp != null ) {
					while ((tmp != null) && !(tmp instanceof ICFBamSchemaDefObj)) {
						tmp = tmp.getObjScope();
					}
					if ((tmp != null) && (tmp instanceof ICFBamSchemaDefObj)) {
						ICFBamSchemaDefObj schemaDef = (ICFBamSchemaDefObj)tmp;
						ret = schemaDef.getRequiredContainerMinorVersion().getRequiredContainerParentMajVer().getRequiredContainerParentSPrj().getRequiredContainerParentTPrj().getRequiredName()
							+ "." + schemaDef.getRequiredContainerMinorVersion().getRequiredContainerParentMajVer().getRequiredContainerParentSPrj().getRequiredContainerParentTPrj().getRequiredContainerParentSDom().getRequiredName()
						    + "." + schemaDef.getRequiredContainerMinorVersion().getRequiredContainerParentMajVer().getRequiredContainerParentSPrj().getRequiredContainerParentTPrj().getRequiredContainerParentSDom().getRequiredContainerParentTld().getRequiredName();
					}
					else {
						ret = System.getenv("HOSTNAME");
					}
				}
//			}
			return( ret );
		}
	}

	protected class MssCFBuiltinSchemaTweak
	extends CFGenKbGelBuiltinObj
	{
		protected final String tweakName;

		public MssCFBuiltinSchemaTweak( ICFGenKbSchemaObj schemaObj, String tweakName ) {
			super( schemaObj );
			this.tweakName = tweakName;
			if (schemaObj instanceof MSSBamCFEngine) {
				((MSSBamCFEngine)schemaObj).defineSchemaTweakName(tweakName);
			}
		}

		public String expand( MssCFGenContext genContext ) {
			String ret = null;

			ICFLibAnyObj genDef;
			final String S_ProcName = "expandSchemaTweak";

			if (genContext == null) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					1,
					"genContext" );
			}

			genDef = genContext.getGenDef();
			if (genDef == null) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"genContext.GenDef" );
			}

			if( ! ( genDef instanceof ICFBamSchemaDefObj ) ) {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"genContext.GenDef",
					genDef,
					"ICFBamSchemaDefObj" );
			}

			ArrayList<ICFBamSchemaTweakObj> arrTweaks = new ArrayList<>();

			ICFBamSchemaDefObj schema = (ICFBamSchemaDefObj)genDef;
			for (ICFBamSchemaRefObj refSchema : schema.getOptionalComponentsSchemaRefs()) {
				ICFBamSchemaDefObj forSchema = refSchema.getOptionalLookupRefSchema();
				if (forSchema != null) {
					for (ICFBamTweakObj tweak : forSchema.getOptionalComponentsTweaks()) {
						ICFBamSchemaTweakObj rtweak = (ICFBamSchemaTweakObj)tweak;
						if (rtweak.getRequiredName().equals(tweakName)) {
							if (!arrTweaks.contains(rtweak)) {
								arrTweaks.add(rtweak);
							}
						}
					}
				}
			}
			for (ICFBamTweakObj tweak : schema.getOptionalComponentsTweaks()) {
				ICFBamSchemaTweakObj rtweak = (ICFBamSchemaTweakObj)tweak;
				if (rtweak.getRequiredName().equals(tweakName)) {
					if (!arrTweaks.contains(rtweak)) {
						arrTweaks.add(rtweak);
					}
				}
			}

			StringBuilder buff = new StringBuilder();
			for (ICFBamSchemaTweakObj tweak: arrTweaks) {
				if (tweak.getRequiredReplacesInherited()) {
					buff.setLength(0);
				}
				buff.append(tweak.getRequiredTweakGelText());
			}

			if(! buff.isEmpty()) {
				StringBuilder execName = new StringBuilder( genDef.getGenDefName() );
				execName.append( "::" );
				execName.append(	genDef.getObjFullName() );
				execName.append( "::" );
				execName.append( tweakName );
				try {
					ICFGenKbGelExecutableObj bin = genContext.getGenEngine().getGelCompiler().compileExecutable( execName.toString(), buff.toString(), null );
					ret = bin.expand( genContext );
				}
				catch (Throwable th) {
					genContext.getGenEngine().getLog().message("ERROR: Could not compile " + genDef.getObjFullName() + " schematweak " + execName.toString() + " text='" + buff.toString() + "' - " + th.getMessage());
					ret = "";
				}
			}
			else {
				ret = "";
			}

			return (ret);
		}
	}

	protected class MssCFBuiltinTableTweak
	extends CFGenKbGelBuiltinObj
	{
		protected final String tweakName;

		public MssCFBuiltinTableTweak( ICFGenKbSchemaObj schemaObj, String tweakName ) {
			super( schemaObj );
			this.tweakName = tweakName;
			if (schemaObj instanceof MSSBamCFEngine) {
				((MSSBamCFEngine)schemaObj).defineTableTweakName(tweakName);
			}
		}

		public String expand( MssCFGenContext genContext ) {
			String ret = null;

			ICFLibAnyObj genDef;
			final String S_ProcName = "expandTableTweak";

			if (genContext == null) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					1,
					"genContext" );
			}

			genDef = genContext.getGenDef();
			if (genDef == null) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"genContext.GenDef" );
			}

			if( ! ( genDef instanceof ICFBamTableObj ) ) {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"genContext.GenDef",
					genDef,
					"ICFBamTableObj" );
			}

			ArrayList<ICFBamTableTweakObj> arrTweaks = new ArrayList<>();

			ICFBamTableObj table = (ICFBamTableObj)genDef;
			while (table != null) {
				for (ICFBamTweakObj tweak : table.getOptionalComponentsTweaks()) {
					ICFBamTableTweakObj rtweak = (ICFBamTableTweakObj)tweak;
					if (rtweak.getRequiredName().equals(tweakName)) {
						if (!arrTweaks.contains(rtweak)) {
							arrTweaks.add(0,rtweak);
						}
					}
				}
				if (table.getOptionalDefSchemaTenantId() != null && table.getOptionalDefSchemaId() != null) {
					ICFBamSchemaDefObj schemaDef = table.getSchema().getSchemaDefTableObj().readSchemaDefByIdIdx(table.getOptionalDefSchemaTenantId(), table.getOptionalDefSchemaId());
					for( ICFBamTableObj curTable : schemaDef.getOptionalComponentsTables()) {
						if (curTable.getRequiredName().equals(table.getRequiredName())) {
							table = curTable;
							break;
						}
					}
				}
				else {
					table = null;
				}
			}

			StringBuilder buff = new StringBuilder();
			for (ICFBamTableTweakObj tweak: arrTweaks) {
				if (tweak.getRequiredReplacesInherited()) {
					buff.setLength(0);
				}
				buff.append(tweak.getRequiredTweakGelText());
			}

			if(! buff.isEmpty()) {
				StringBuilder execName = new StringBuilder( genDef.getGenDefName() );
				execName.append( "::" );
				execName.append(	genDef.getObjFullName() );
				execName.append( "::" );
				execName.append( tweakName );
				try {
					ICFGenKbGelExecutableObj bin = genContext.getGenEngine().getGelCompiler().compileExecutable( execName.toString(), buff.toString(), null );
					ret = bin.expand( genContext );
				}
				catch (Throwable th) {
					genContext.getGenEngine().getLog().message("ERROR: Could not compile " + genDef.getObjFullName() + " tabletweak " + execName.toString() + " text='" + buff.toString() + "' - " + th.getMessage());
					ret = "";
				}
			}
			else {
				ret = "";
			}

			return (ret);
		}
	}

	protected class MssCFBuiltinIndexTweak
	extends CFGenKbGelBuiltinObj
	{
		protected final String tweakName;

		public MssCFBuiltinIndexTweak( ICFGenKbSchemaObj schemaObj, String tweakName ) {
			super( schemaObj );
			this.tweakName = tweakName;
			if (schemaObj instanceof MSSBamCFEngine) {
				((MSSBamCFEngine)schemaObj).defineIndexTweakName(tweakName);
			}
		}

		public String expand( MssCFGenContext genContext ) {
			String ret = null;

			ICFLibAnyObj genDef;
			final String S_ProcName = "expandIndexTweak";

			if (genContext == null) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					1,
					"genContext" );
			}

			genDef = genContext.getGenDef();
			if (genDef == null) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"genContext.GenDef" );
			}

			if( ! ( genDef instanceof ICFBamIndexObj ) ) {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"genContext.GenDef",
					genDef,
					"ICFBamIndexObj" );
			}

			ArrayList<ICFBamIndexTweakObj> arrTweaks = new ArrayList<>();

			ICFBamIndexObj index = (ICFBamIndexObj)genDef;
			while (index != null) {
				for (ICFBamTweakObj tweak : index.getOptionalComponentsTweaks()) {
					ICFBamIndexTweakObj rtweak = (ICFBamIndexTweakObj)tweak;
					if (rtweak.getRequiredName().equals(tweakName)) {
						if (!arrTweaks.contains(rtweak)) {
							arrTweaks.add(0,rtweak);
						}
					}
				}
				ICFBamTableObj table = null;
				if (index.getOptionalDefSchemaTenantId() != null && index.getOptionalDefSchemaId() != null) {
					ICFBamSchemaDefObj schemaDef = index.getSchema().getSchemaDefTableObj().readSchemaDefByIdIdx(index.getOptionalDefSchemaTenantId().longValue(), index.getOptionalDefSchemaId().longValue());
					for( ICFBamTableObj curTable : schemaDef.getOptionalComponentsTables()) {
						if (index.getRequiredContainerTable().getRequiredName().equals(curTable.getRequiredName())) {
							table = curTable;
							break;
						}
					}
				}
				if (table != null) {
					for( ICFBamIndexObj curIndex: table.getOptionalComponentsIndex()) {
						if (index.getRequiredName().equals(curIndex.getRequiredName())) {
							index = curIndex;
							break;
						}
					}
					if (index != null && index.getRequiredContainerTable() != table) {
						index = null;
					}
				}
				else {
					index = null;
				}
			}

			StringBuilder buff = new StringBuilder();
			for (ICFBamIndexTweakObj tweak: arrTweaks) {
				if (tweak.getRequiredReplacesInherited()) {
					buff.setLength(0);
				}
				buff.append(tweak.getRequiredTweakGelText());
			}

			if(! buff.isEmpty()) {
				StringBuilder execName = new StringBuilder( genDef.getGenDefName() );
				execName.append( "::" );
				execName.append(	genDef.getObjFullName() );
				execName.append( "::" );
				execName.append( tweakName );
				try {
					ICFGenKbGelExecutableObj bin = genContext.getGenEngine().getGelCompiler().compileExecutable( execName.toString(), buff.toString(), null );
					ret = bin.expand( genContext );
				}
				catch (Throwable th) {
					genContext.getGenEngine().getLog().message("ERROR: Could not compile " + genDef.getObjFullName() + " indextweak " + execName.toString() + " text='" + buff.toString() + "' - " + th.getMessage());
					ret = "";
				}
			}
			else {
				ret = "";
			}

			return (ret);
		}
	}

	protected ICFGenKbGelInstructionObj compileMacro( String macro )
	{
		boolean noSuperCompiler = true;
		ICFGenKbGelInstructionObj ret = null;

		if( macro == null ) {
			ret = super.compileMacro( "" );
			noSuperCompiler = false;
		}
		else if( macro.length() == 0 ) {
			ret = super.compileMacro( macro );
			noSuperCompiler = false;
		}
		else if( macro.startsWith( _BUILTIN_SCHEMATWEAK)) {
			String afterKeyword = macro.substring(_BUILTIN_SCHEMATWEAK.length());
			int afterWhite = 0;
			while (afterWhite < afterKeyword.length() && Character.isWhitespace(afterKeyword.charAt(afterWhite))) {
				afterWhite ++;
			}
			if (afterWhite > 0 && afterWhite < afterKeyword.length()) {
				afterKeyword = afterKeyword.substring(afterWhite);
			}
			else if(afterWhite > 0) {
				afterKeyword = "";
			}
			if (!afterKeyword.isEmpty() && !afterKeyword.isBlank()) {
				ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinSchemaTweak( genEngine, afterKeyword ); 
				ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
				builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
				builtinEdit.setRequiredContainerGelCache( myGelCache );
				builtinEdit.setRequiredSourceText( macro );
				builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
				ret = builtinObj;
			}
			else {
				ICFGenKbGelErrorObj errObj = new CFGenKbGelErrorObj(genEngine);
				ICFGenKbGelErrorEditObj errEdit = (ICFGenKbGelErrorEditObj)errObj.beginEdit();
				errEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
				errEdit.setRequiredContainerGelCache( myGelCache );
				errEdit.setRequiredSourceText( macro );
				errObj = (ICFGenKbGelErrorObj)errEdit.create();
				ret = errObj;
			}
		}
		else if( macro.startsWith( _BUILTIN_TABLETWEAK)) {
			String afterKeyword = macro.substring(_BUILTIN_TABLETWEAK.length());
			int afterWhite = 0;
			while (afterWhite < afterKeyword.length() && Character.isWhitespace(afterKeyword.charAt(afterWhite))) {
				afterWhite ++;
			}
			if (afterWhite > 0) {
				if (afterWhite < afterKeyword.length()) {
					afterKeyword = afterKeyword.substring(afterWhite);
				}
				else {
					afterKeyword = "";
				}
			}
			else {
				afterKeyword = "";
			}
			if (!afterKeyword.isEmpty() && !afterKeyword.isBlank()) {
				ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinTableTweak( genEngine, afterKeyword ); 
				ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
				builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
				builtinEdit.setRequiredContainerGelCache( myGelCache );
				builtinEdit.setRequiredSourceText( macro );
				builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
				ret = builtinObj;
			}
			else {
				ICFGenKbGelErrorObj errObj = new CFGenKbGelErrorObj(genEngine);
				ICFGenKbGelErrorEditObj errEdit = (ICFGenKbGelErrorEditObj)errObj.beginEdit();
				errEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
				errEdit.setRequiredContainerGelCache( myGelCache );
				errEdit.setRequiredSourceText( macro );
				errObj = (ICFGenKbGelErrorObj)errEdit.create();
				ret = errObj;
			}
		}
		else if( macro.startsWith( _BUILTIN_INDEXTWEAK)) {
			String afterKeyword = macro.substring(_BUILTIN_INDEXTWEAK.length());
			int afterWhite = 0;
			while (afterWhite < afterKeyword.length() && Character.isWhitespace(afterKeyword.charAt(afterWhite))) {
				afterWhite ++;
			}
			if (afterWhite > 0) {
				if (afterWhite < afterKeyword.length()) {
					afterKeyword = afterKeyword.substring(afterWhite);
				}
				else {
					afterKeyword = "";
				}
			}
			else {
				afterKeyword = "";
			}
			if (!afterKeyword.isEmpty() && !afterKeyword.isBlank()) {
				ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinIndexTweak( genEngine, afterKeyword ); 
				ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
				builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
				builtinEdit.setRequiredContainerGelCache( myGelCache );
				builtinEdit.setRequiredSourceText( macro );
				builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
				ret = builtinObj;
			}
			else {
				ICFGenKbGelErrorObj errObj = new CFGenKbGelErrorObj(genEngine);
				ICFGenKbGelErrorEditObj errEdit = (ICFGenKbGelErrorEditObj)errObj.beginEdit();
				errEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
				errEdit.setRequiredContainerGelCache( myGelCache );
				errEdit.setRequiredSourceText( macro );
				errObj = (ICFGenKbGelErrorObj)errEdit.create();
				ret = errObj;
			}
		}
		else if( macro.equals( _BUILTIN_CODEFACTORYVERSION ) ) {
			ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinCodeFactoryVersion( genEngine ); 
			ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
			builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
			builtinEdit.setRequiredContainerGelCache( myGelCache );
			builtinEdit.setRequiredSourceText( macro );
			builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
			ret = builtinObj;
		}
		else if( macro.equals( _BUILTIN_PROJECTNAME ) ) {
			ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinProjectName( genEngine ); 
			ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
			builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
			builtinEdit.setRequiredContainerGelCache( myGelCache );
			builtinEdit.setRequiredSourceText( macro );
			builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
			ret = builtinObj;
		}
		else if (macro.equals(_BUILTIN_JAVAPACKAGE)) {
			ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinJavaPackage( genEngine ); 
			ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
			builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
			builtinEdit.setRequiredContainerGelCache( myGelCache );
			builtinEdit.setRequiredSourceText( macro );
			builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
			ret = builtinObj;
		}
		else if (macro.equals(_BUILTIN_JAVADEFPACKAGE)) {
			ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinJavaDefPackage( genEngine ); 
			ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
			builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
			builtinEdit.setRequiredContainerGelCache( myGelCache );
			builtinEdit.setRequiredSourceText( macro );
			builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
			ret = builtinObj;
		}
		else if (macro.equals(_BUILTIN_GENPACKAGE)) {
			ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinGenPackage( genEngine ); 
			ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
			builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
			builtinEdit.setRequiredContainerGelCache( myGelCache );
			builtinEdit.setRequiredSourceText( macro );
			builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
			ret = builtinObj;
		}
		else if( macro.equals( _BUILTIN_GENBASEPACKAGE ) ) {
			ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinGenBasePackage( genEngine ); 
			ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
			builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
			builtinEdit.setRequiredContainerGelCache( myGelCache );
			builtinEdit.setRequiredSourceText( macro );
			builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
			ret = builtinObj;
		}
		else if( macro.equals( _BUILTIN_GENFULLPACKAGE ) ) {
			ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinGenFullPackage( genEngine ); 
			ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
			builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
			builtinEdit.setRequiredContainerGelCache( myGelCache );
			builtinEdit.setRequiredSourceText( macro );
			builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
			ret = builtinObj;
		}
		else if( macro.equals( _BUILTIN_GENPACKAGEDIR ) ) {
			ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinGenPackageDir( genEngine ); 
			ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
			builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
			builtinEdit.setRequiredContainerGelCache( myGelCache );
			builtinEdit.setRequiredSourceText( macro );
			builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
			ret = builtinObj;
		}
		else if( macro.equals( _BUILTIN_GENPACKAGEFULLDIR ) ) {
			ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinGenPackageFullDir( genEngine ); 
			ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
			builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
			builtinEdit.setRequiredContainerGelCache( myGelCache );
			builtinEdit.setRequiredSourceText( macro );
			builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
			ret = builtinObj;
		}
		else if( macro.equals( _BUILTIN_SCHEMAHOSTNAME )) {
			ICFGenKbGelBuiltinObj builtinObj = new MssCFBuiltinSchemaHostName(genEngine);
			ICFGenKbGelBuiltinEditObj builtinEdit = (ICFGenKbGelBuiltinEditObj)builtinObj.beginEdit();
			builtinEdit.setRequiredOwnerTenant( myGelCache.getRequiredOwnerTenant() );
			builtinEdit.setRequiredContainerGelCache( myGelCache );
			builtinEdit.setRequiredSourceText( macro );
			builtinObj = (ICFGenKbGelBuiltinObj)builtinEdit.create();
			ret = builtinObj;
		}
		else {
			ret = super.compileMacro( macro );
			noSuperCompiler = false;
		}
		if( ( ret == null ) && noSuperCompiler ) {
			ret = super.compileMacro( macro );
		}
		return( ret );
	}
}
