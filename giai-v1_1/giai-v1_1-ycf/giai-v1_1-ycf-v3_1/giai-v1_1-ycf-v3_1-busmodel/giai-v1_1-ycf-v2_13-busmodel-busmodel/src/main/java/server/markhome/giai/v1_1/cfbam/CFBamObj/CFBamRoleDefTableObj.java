/*
 *	server.markhome.giai.v1_1.ycf.v3_1.busmodel.busmodel - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Generated Business Application Model
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These driver data files are part of MSS Code Factory 3.1, intended to be used with the Yorkton Code Fractal 3.1 Knowledge Base and executables.
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 3.1 Generated Business Application Model source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal requirements
 *	for your product and tool development plans, arranging payment using Canadian legal currency transfer facilities, and receiving your customized Commercial License
 *	granting permission to extend and enhance the licensed code.  The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Generated Business Application Model is an "ethical" project because all of the source code requires that users, developers, integrators, or
 *	distributors of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court
 *	of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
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

package server.markhome.giai.v1_1.ycf.v3_1.busmodel.busmodel;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsec.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfint.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsecobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfintobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbam.*;

public class CFBamRoleDefTableObj
	implements ICFBamRoleDefTableObj
{
	protected ICFBamSchemaObj schema;
	private Map<CFBamRoleDefPKey, ICFBamRoleDefObj> members;
	private Map<CFBamRoleDefPKey, ICFBamRoleDefObj> allRoleDef;
	private Map< CFBamRoleDefByUNameIdxKey,
		ICFBamRoleDefObj > indexByUNameIdx;
	private Map< CFBamRoleDefByUDefIdxKey,
		ICFBamRoleDefObj > indexByUDefIdx;
	private Map< CFBamRoleDefByRoleDefTentIdxKey,
		Map<CFBamRoleDefPKey, ICFBamRoleDefObj > > indexByRoleDefTentIdx;
	private Map< CFBamRoleDefByScopeIdxKey,
		Map<CFBamRoleDefPKey, ICFBamRoleDefObj > > indexByScopeIdx;
	private Map< CFBamRoleDefByDefSchemaIdxKey,
		Map<CFBamRoleDefPKey, ICFBamRoleDefObj > > indexByDefSchemaIdx;
	public static String TABLE_NAME = "RoleDef";
	public static String TABLE_DBNAME = "roledef";

	public CFBamRoleDefTableObj() {
		schema = null;
		members = new HashMap<CFBamRoleDefPKey, ICFBamRoleDefObj>();
		allRoleDef = null;
		indexByUNameIdx = null;
		indexByUDefIdx = null;
		indexByRoleDefTentIdx = null;
		indexByScopeIdx = null;
		indexByDefSchemaIdx = null;
	}

	public CFBamRoleDefTableObj( ICFBamSchemaObj argSchema ) {
		schema = (ICFBamSchemaObj)argSchema;
		members = new HashMap<CFBamRoleDefPKey, ICFBamRoleDefObj>();
		allRoleDef = null;
		indexByUNameIdx = null;
		indexByUDefIdx = null;
		indexByRoleDefTentIdx = null;
		indexByScopeIdx = null;
		indexByDefSchemaIdx = null;
	}

	public ICFBamSchemaObj getSchema() {
		return( schema );
	}

	public void setSchema( ICFBamSchemaObj value ) {
		schema = (ICFBamSchemaObj)value;
	}

	public String getTableName() {
		return( TABLE_NAME );
	}

	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	public Class getObjQualifyingClass() {
		return( ICFBamSchemaDefObj.class );
	}


	public void minimizeMemory() {
		allRoleDef = null;
		indexByUNameIdx = null;
		indexByUDefIdx = null;
		indexByRoleDefTentIdx = null;
		indexByScopeIdx = null;
		indexByDefSchemaIdx = null;
		List<ICFBamRoleDefObj> toForget = new LinkedList<ICFBamRoleDefObj>();
		ICFBamRoleDefObj cur = null;
		Iterator<ICFBamRoleDefObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFBamRoleDefObj.
	 */
	public ICFBamRoleDefObj newInstance() {
		ICFBamRoleDefObj inst = new CFBamRoleDefObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFBamRoleDefObj.
	 */
	public ICFBamRoleDefEditObj newEditInstance( ICFBamRoleDefObj orig ) {
		ICFBamRoleDefEditObj edit = new CFBamRoleDefEditObj( orig );
		return( edit );
	}

	public ICFBamRoleDefObj constructByClassCode( String argClassCode ) {
		ICFBamRoleDefObj obj = null;
		if( argClassCode.equals( "a88d" ) ) {
			obj = ((ICFBamSchemaObj)schema).getRoleDefTableObj().newInstance();
		}
		else if( argClassCode.equals( "a88e" ) ) {
			obj = ((ICFBamSchemaObj)schema).getSchemaRoleTableObj().newInstance();
		}
		return( obj );
	}

	public ICFBamRoleDefObj realiseRoleDef( ICFBamRoleDefObj Obj ) {
		ICFBamRoleDefObj obj = Obj;
		CFBamRoleDefPKey pkey = obj.getPKey();
		ICFBamRoleDefObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ICFBamRoleDefObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByUNameIdx != null ) {
				CFBamRoleDefByUNameIdxKey keyUNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredScopeId( keepObj.getRequiredScopeId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}

			if( indexByUDefIdx != null ) {
				CFBamRoleDefByUDefIdxKey keyUDefIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUDefIdxKey();
				keyUDefIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUDefIdx.setRequiredScopeId( keepObj.getRequiredScopeId() );
				keyUDefIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyUDefIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				keyUDefIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUDefIdx.remove( keyUDefIdx );
			}

			if( indexByRoleDefTentIdx != null ) {
				CFBamRoleDefByRoleDefTentIdxKey keyRoleDefTentIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newRoleDefTentIdxKey();
				keyRoleDefTentIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFBamRoleDefPKey, ICFBamRoleDefObj > mapRoleDefTentIdx = indexByRoleDefTentIdx.get( keyRoleDefTentIdx );
				if( mapRoleDefTentIdx != null ) {
					mapRoleDefTentIdx.remove( keepObj.getPKey() );
					if( mapRoleDefTentIdx.size() <= 0 ) {
						indexByRoleDefTentIdx.remove( keyRoleDefTentIdx );
					}
				}
			}

			if( indexByScopeIdx != null ) {
				CFBamRoleDefByScopeIdxKey keyScopeIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newScopeIdxKey();
				keyScopeIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyScopeIdx.setRequiredScopeId( keepObj.getRequiredScopeId() );
				Map<CFBamRoleDefPKey, ICFBamRoleDefObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.remove( keepObj.getPKey() );
					if( mapScopeIdx.size() <= 0 ) {
						indexByScopeIdx.remove( keyScopeIdx );
					}
				}
			}

			if( indexByDefSchemaIdx != null ) {
				CFBamRoleDefByDefSchemaIdxKey keyDefSchemaIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<CFBamRoleDefPKey, ICFBamRoleDefObj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					mapDefSchemaIdx.remove( keepObj.getPKey() );
					if( mapDefSchemaIdx.size() <= 0 ) {
						indexByDefSchemaIdx.remove( keyDefSchemaIdx );
					}
				}
			}

			keepObj.setBuff( Obj.getBuff() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByUNameIdx != null ) {
				CFBamRoleDefByUNameIdxKey keyUNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredScopeId( keepObj.getRequiredScopeId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( indexByUDefIdx != null ) {
				CFBamRoleDefByUDefIdxKey keyUDefIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUDefIdxKey();
				keyUDefIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUDefIdx.setRequiredScopeId( keepObj.getRequiredScopeId() );
				keyUDefIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyUDefIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				keyUDefIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUDefIdx.put( keyUDefIdx, keepObj );
			}

			if( indexByRoleDefTentIdx != null ) {
				CFBamRoleDefByRoleDefTentIdxKey keyRoleDefTentIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newRoleDefTentIdxKey();
				keyRoleDefTentIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFBamRoleDefPKey, ICFBamRoleDefObj > mapRoleDefTentIdx = indexByRoleDefTentIdx.get( keyRoleDefTentIdx );
				if( mapRoleDefTentIdx != null ) {
					mapRoleDefTentIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				CFBamRoleDefByScopeIdxKey keyScopeIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newScopeIdxKey();
				keyScopeIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyScopeIdx.setRequiredScopeId( keepObj.getRequiredScopeId() );
				Map<CFBamRoleDefPKey, ICFBamRoleDefObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDefSchemaIdx != null ) {
				CFBamRoleDefByDefSchemaIdxKey keyDefSchemaIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<CFBamRoleDefPKey, ICFBamRoleDefObj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					mapDefSchemaIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allRoleDef != null ) {
				allRoleDef.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allRoleDef != null ) {
				allRoleDef.put( keepObj.getPKey(), keepObj );
			}

			if( indexByUNameIdx != null ) {
				CFBamRoleDefByUNameIdxKey keyUNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredScopeId( keepObj.getRequiredScopeId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( indexByUDefIdx != null ) {
				CFBamRoleDefByUDefIdxKey keyUDefIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUDefIdxKey();
				keyUDefIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUDefIdx.setRequiredScopeId( keepObj.getRequiredScopeId() );
				keyUDefIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyUDefIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				keyUDefIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUDefIdx.put( keyUDefIdx, keepObj );
			}

			if( indexByRoleDefTentIdx != null ) {
				CFBamRoleDefByRoleDefTentIdxKey keyRoleDefTentIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newRoleDefTentIdxKey();
				keyRoleDefTentIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFBamRoleDefPKey, ICFBamRoleDefObj > mapRoleDefTentIdx = indexByRoleDefTentIdx.get( keyRoleDefTentIdx );
				if( mapRoleDefTentIdx != null ) {
					mapRoleDefTentIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				CFBamRoleDefByScopeIdxKey keyScopeIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newScopeIdxKey();
				keyScopeIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyScopeIdx.setRequiredScopeId( keepObj.getRequiredScopeId() );
				Map<CFBamRoleDefPKey, ICFBamRoleDefObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDefSchemaIdx != null ) {
				CFBamRoleDefByDefSchemaIdxKey keyDefSchemaIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<CFBamRoleDefPKey, ICFBamRoleDefObj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					mapDefSchemaIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	public ICFBamRoleDefObj createRoleDef( ICFBamRoleDefObj Obj ) {
		ICFBamRoleDefObj obj = Obj;
		CFBamRoleDefBuff buff = obj.getRoleDefBuff();
		((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().createRoleDef(
			schema.getAuthorization(),
			buff );
		obj.copyBuffToPKey();
		if( obj.getPKey().getClassCode().equals( "a88d" ) ) {
			obj = (ICFBamRoleDefObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	public ICFBamRoleDefObj readRoleDef( CFBamRoleDefPKey pkey ) {
		return( readRoleDef( pkey, false ) );
	}

	public ICFBamRoleDefObj readRoleDef( CFBamRoleDefPKey pkey, boolean forceRead ) {
		ICFBamRoleDefObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			CFBamRoleDefBuff readBuff = ((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().readDerivedByIdIdx( schema.getAuthorization(),
				pkey.getRequiredTenantId(),
				pkey.getRequiredId() );
			if( readBuff != null ) {
				obj = (ICFBamRoleDefObj)schema.getRoleDefTableObj().constructByClassCode( readBuff.getClassCode() );
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newPKey() );
				obj.setBuff( readBuff );
				obj = (ICFBamRoleDefObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFBamRoleDefObj readCachedRoleDef( CFBamRoleDefPKey pkey ) {
		ICFBamRoleDefObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	public void reallyDeepDisposeRoleDef( ICFBamRoleDefObj obj )
	{
		final String S_ProcName = "CFBamRoleDefTableObj.reallyDeepDisposeRoleDef() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		CFBamRoleDefPKey pkey = obj.getPKey();
		ICFBamRoleDefObj existing = readCachedRoleDef( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		CFBamRoleDefByUNameIdxKey keyUNameIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUNameIdxKey();
		keyUNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUNameIdx.setRequiredScopeId( existing.getRequiredScopeId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		CFBamRoleDefByUDefIdxKey keyUDefIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUDefIdxKey();
		keyUDefIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUDefIdx.setRequiredScopeId( existing.getRequiredScopeId() );
		keyUDefIdx.setOptionalDefSchemaTenantId( existing.getOptionalDefSchemaTenantId() );
		keyUDefIdx.setOptionalDefSchemaId( existing.getOptionalDefSchemaId() );
		keyUDefIdx.setRequiredName( existing.getRequiredName() );

		CFBamRoleDefByRoleDefTentIdxKey keyRoleDefTentIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newRoleDefTentIdxKey();
		keyRoleDefTentIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFBamRoleDefByScopeIdxKey keyScopeIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newScopeIdxKey();
		keyScopeIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyScopeIdx.setRequiredScopeId( existing.getRequiredScopeId() );

		CFBamRoleDefByDefSchemaIdxKey keyDefSchemaIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newDefSchemaIdxKey();
		keyDefSchemaIdx.setOptionalDefSchemaTenantId( existing.getOptionalDefSchemaTenantId() );
		keyDefSchemaIdx.setOptionalDefSchemaId( existing.getOptionalDefSchemaId() );



		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}

		if( indexByUDefIdx != null ) {
			indexByUDefIdx.remove( keyUDefIdx );
		}

		if( indexByRoleDefTentIdx != null ) {
			if( indexByRoleDefTentIdx.containsKey( keyRoleDefTentIdx ) ) {
				indexByRoleDefTentIdx.get( keyRoleDefTentIdx ).remove( pkey );
				if( indexByRoleDefTentIdx.get( keyRoleDefTentIdx ).size() <= 0 ) {
					indexByRoleDefTentIdx.remove( keyRoleDefTentIdx );
				}
			}
		}

		if( indexByScopeIdx != null ) {
			if( indexByScopeIdx.containsKey( keyScopeIdx ) ) {
				indexByScopeIdx.get( keyScopeIdx ).remove( pkey );
				if( indexByScopeIdx.get( keyScopeIdx ).size() <= 0 ) {
					indexByScopeIdx.remove( keyScopeIdx );
				}
			}
		}

		if( indexByDefSchemaIdx != null ) {
			if( indexByDefSchemaIdx.containsKey( keyDefSchemaIdx ) ) {
				indexByDefSchemaIdx.get( keyDefSchemaIdx ).remove( pkey );
				if( indexByDefSchemaIdx.get( keyDefSchemaIdx ).size() <= 0 ) {
					indexByDefSchemaIdx.remove( keyDefSchemaIdx );
				}
			}
		}


	}
	public void deepDisposeRoleDef( CFBamRoleDefPKey pkey ) {
		ICFBamRoleDefObj obj = readCachedRoleDef( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFBamRoleDefObj lockRoleDef( CFBamRoleDefPKey pkey ) {
		ICFBamRoleDefObj locked = null;
		CFBamRoleDefBuff lockBuff = ((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().lockDerived( schema.getAuthorization(), pkey );
		if( lockBuff != null ) {
				locked = (ICFBamRoleDefObj)schema.getRoleDefTableObj().constructByClassCode( lockBuff.getClassCode() );
			locked.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newPKey() );
			locked.setBuff( lockBuff );
			locked = (ICFBamRoleDefObj)locked.realise();
		}
		else {
			throw new CFLibCollisionDetectedException( getClass(), "lockRoleDef", pkey );
		}
		return( locked );
	}

	public List<ICFBamRoleDefObj> readAllRoleDef() {
		return( readAllRoleDef( false ) );
	}

	public List<ICFBamRoleDefObj> readAllRoleDef( boolean forceRead ) {
		final String S_ProcName = "readAllRoleDef";
		if( ( allRoleDef == null ) || forceRead ) {
			Map<CFBamRoleDefPKey, ICFBamRoleDefObj> map = new HashMap<CFBamRoleDefPKey,ICFBamRoleDefObj>();
			allRoleDef = map;
			CFBamRoleDefBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().readAllDerived( schema.getAuthorization() );
			CFBamRoleDefBuff buff;
			ICFBamRoleDefObj obj;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFBamRoleDefObj)schema.getRoleDefTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newPKey() );
				obj.setBuff( buff );
				ICFBamRoleDefObj realised = (ICFBamRoleDefObj)obj.realise();
			}
		}
		int len = allRoleDef.size();
		ICFBamRoleDefObj arr[] = new ICFBamRoleDefObj[len];
		Iterator<ICFBamRoleDefObj> valIter = allRoleDef.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFBamRoleDefObj> arrayList = new ArrayList<ICFBamRoleDefObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamRoleDefObj> cmp = new Comparator<ICFBamRoleDefObj>() {
			public int compare( ICFBamRoleDefObj lhs, ICFBamRoleDefObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamRoleDefPKey lhsPKey = lhs.getPKey();
					CFBamRoleDefPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamRoleDefObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFBamRoleDefObj> readCachedAllRoleDef() {
		final String S_ProcName = "readCachedAllRoleDef";
		ArrayList<ICFBamRoleDefObj> arrayList = new ArrayList<ICFBamRoleDefObj>();
		if( allRoleDef != null ) {
			int len = allRoleDef.size();
			ICFBamRoleDefObj arr[] = new ICFBamRoleDefObj[len];
			Iterator<ICFBamRoleDefObj> valIter = allRoleDef.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFLibArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFLibArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<ICFBamRoleDefObj> cmp = new Comparator<ICFBamRoleDefObj>() {
			public int compare( ICFBamRoleDefObj lhs, ICFBamRoleDefObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamRoleDefPKey lhsPKey = lhs.getPKey();
					CFBamRoleDefPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFBamRoleDefObj readRoleDefByIdIdx( long TenantId,
		long Id )
	{
		return( readRoleDefByIdIdx( TenantId,
			Id,
			false ) );
	}

	public ICFBamRoleDefObj readRoleDefByIdIdx( long TenantId,
		long Id, boolean forceRead )
	{
		CFBamRoleDefPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		ICFBamRoleDefObj obj = readRoleDef( pkey, forceRead );
		return( obj );
	}

	public ICFBamRoleDefObj readRoleDefByUNameIdx( long TenantId,
		long ScopeId,
		String Name )
	{
		return( readRoleDefByUNameIdx( TenantId,
			ScopeId,
			Name,
			false ) );
	}

	public ICFBamRoleDefObj readRoleDefByUNameIdx( long TenantId,
		long ScopeId,
		String Name, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< CFBamRoleDefByUNameIdxKey,
				ICFBamRoleDefObj >();
		}
		CFBamRoleDefByUNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredScopeId( ScopeId );
		key.setRequiredName( Name );
		ICFBamRoleDefObj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			CFBamRoleDefBuff buff = ((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().readDerivedByUNameIdx( schema.getAuthorization(),
				TenantId,
				ScopeId,
				Name );
			if( buff != null ) {
				obj = (ICFBamRoleDefObj)schema.getRoleDefTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newPKey() );
				obj.setBuff( buff );
				obj = (ICFBamRoleDefObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFBamRoleDefObj readRoleDefByUDefIdx( long TenantId,
		long ScopeId,
		Long DefSchemaTenantId,
		Long DefSchemaId,
		String Name )
	{
		return( readRoleDefByUDefIdx( TenantId,
			ScopeId,
			DefSchemaTenantId,
			DefSchemaId,
			Name,
			false ) );
	}

	public ICFBamRoleDefObj readRoleDefByUDefIdx( long TenantId,
		long ScopeId,
		Long DefSchemaTenantId,
		Long DefSchemaId,
		String Name, boolean forceRead )
	{
		if( indexByUDefIdx == null ) {
			indexByUDefIdx = new HashMap< CFBamRoleDefByUDefIdxKey,
				ICFBamRoleDefObj >();
		}
		CFBamRoleDefByUDefIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUDefIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredScopeId( ScopeId );
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		key.setRequiredName( Name );
		ICFBamRoleDefObj obj = null;
		if( ( ! forceRead ) && indexByUDefIdx.containsKey( key ) ) {
			obj = indexByUDefIdx.get( key );
		}
		else {
			CFBamRoleDefBuff buff = ((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().readDerivedByUDefIdx( schema.getAuthorization(),
				TenantId,
				ScopeId,
				DefSchemaTenantId,
				DefSchemaId,
				Name );
			if( buff != null ) {
				obj = (ICFBamRoleDefObj)schema.getRoleDefTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newPKey() );
				obj.setBuff( buff );
				obj = (ICFBamRoleDefObj)obj.realise();
			}
		}
		return( obj );
	}

	public List<ICFBamRoleDefObj> readRoleDefByRoleDefTentIdx( long TenantId )
	{
		return( readRoleDefByRoleDefTentIdx( TenantId,
			false ) );
	}

	public List<ICFBamRoleDefObj> readRoleDefByRoleDefTentIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readRoleDefByRoleDefTentIdx";
		CFBamRoleDefByRoleDefTentIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newRoleDefTentIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<CFBamRoleDefPKey, ICFBamRoleDefObj> dict;
		if( indexByRoleDefTentIdx == null ) {
			indexByRoleDefTentIdx = new HashMap< CFBamRoleDefByRoleDefTentIdxKey,
				Map< CFBamRoleDefPKey, ICFBamRoleDefObj > >();
		}
		if( ( ! forceRead ) && indexByRoleDefTentIdx.containsKey( key ) ) {
			dict = indexByRoleDefTentIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamRoleDefPKey, ICFBamRoleDefObj>();
			ICFBamRoleDefObj obj;
			CFBamRoleDefBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().readDerivedByRoleDefTentIdx( schema.getAuthorization(),
				TenantId );
			CFBamRoleDefBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFBamRoleDefObj)schema.getRoleDefTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newPKey() );
				obj.setBuff( buff );
				ICFBamRoleDefObj realised = (ICFBamRoleDefObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByRoleDefTentIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamRoleDefObj arr[] = new ICFBamRoleDefObj[len];
		Iterator<ICFBamRoleDefObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFBamRoleDefObj> arrayList = new ArrayList<ICFBamRoleDefObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamRoleDefObj> cmp = new Comparator<ICFBamRoleDefObj>() {
			public int compare( ICFBamRoleDefObj lhs, ICFBamRoleDefObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamRoleDefPKey lhsPKey = lhs.getPKey();
					CFBamRoleDefPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamRoleDefObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFBamRoleDefObj> readRoleDefByScopeIdx( long TenantId,
		long ScopeId )
	{
		return( readRoleDefByScopeIdx( TenantId,
			ScopeId,
			false ) );
	}

	public List<ICFBamRoleDefObj> readRoleDefByScopeIdx( long TenantId,
		long ScopeId,
		boolean forceRead )
	{
		final String S_ProcName = "readRoleDefByScopeIdx";
		CFBamRoleDefByScopeIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newScopeIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredScopeId( ScopeId );
		Map<CFBamRoleDefPKey, ICFBamRoleDefObj> dict;
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< CFBamRoleDefByScopeIdxKey,
				Map< CFBamRoleDefPKey, ICFBamRoleDefObj > >();
		}
		if( ( ! forceRead ) && indexByScopeIdx.containsKey( key ) ) {
			dict = indexByScopeIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamRoleDefPKey, ICFBamRoleDefObj>();
			ICFBamRoleDefObj obj;
			CFBamRoleDefBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().readDerivedByScopeIdx( schema.getAuthorization(),
				TenantId,
				ScopeId );
			CFBamRoleDefBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFBamRoleDefObj)schema.getRoleDefTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newPKey() );
				obj.setBuff( buff );
				ICFBamRoleDefObj realised = (ICFBamRoleDefObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByScopeIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamRoleDefObj arr[] = new ICFBamRoleDefObj[len];
		Iterator<ICFBamRoleDefObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFBamRoleDefObj> arrayList = new ArrayList<ICFBamRoleDefObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamRoleDefObj> cmp = new Comparator<ICFBamRoleDefObj>() {
			public int compare( ICFBamRoleDefObj lhs, ICFBamRoleDefObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamRoleDefPKey lhsPKey = lhs.getPKey();
					CFBamRoleDefPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamRoleDefObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFBamRoleDefObj> readRoleDefByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		return( readRoleDefByDefSchemaIdx( DefSchemaTenantId,
			DefSchemaId,
			false ) );
	}

	public List<ICFBamRoleDefObj> readRoleDefByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId,
		boolean forceRead )
	{
		final String S_ProcName = "readRoleDefByDefSchemaIdx";
		CFBamRoleDefByDefSchemaIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		Map<CFBamRoleDefPKey, ICFBamRoleDefObj> dict;
		if( indexByDefSchemaIdx == null ) {
			indexByDefSchemaIdx = new HashMap< CFBamRoleDefByDefSchemaIdxKey,
				Map< CFBamRoleDefPKey, ICFBamRoleDefObj > >();
		}
		if( ( ! forceRead ) && indexByDefSchemaIdx.containsKey( key ) ) {
			dict = indexByDefSchemaIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamRoleDefPKey, ICFBamRoleDefObj>();
			ICFBamRoleDefObj obj;
			CFBamRoleDefBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().readDerivedByDefSchemaIdx( schema.getAuthorization(),
				DefSchemaTenantId,
				DefSchemaId );
			CFBamRoleDefBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = (ICFBamRoleDefObj)schema.getRoleDefTableObj().constructByClassCode( buff.getClassCode() );
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newPKey() );
				obj.setBuff( buff );
				ICFBamRoleDefObj realised = (ICFBamRoleDefObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByDefSchemaIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamRoleDefObj arr[] = new ICFBamRoleDefObj[len];
		Iterator<ICFBamRoleDefObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFBamRoleDefObj> arrayList = new ArrayList<ICFBamRoleDefObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamRoleDefObj> cmp = new Comparator<ICFBamRoleDefObj>() {
			public int compare( ICFBamRoleDefObj lhs, ICFBamRoleDefObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamRoleDefPKey lhsPKey = lhs.getPKey();
					CFBamRoleDefPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamRoleDefObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFBamRoleDefObj readCachedRoleDefByIdIdx( long TenantId,
		long Id )
	{
		ICFBamRoleDefObj obj = null;
		CFBamRoleDefPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		obj = readCachedRoleDef( pkey );
		return( obj );
	}

	public ICFBamRoleDefObj readCachedRoleDefByUNameIdx( long TenantId,
		long ScopeId,
		String Name )
	{
		ICFBamRoleDefObj obj = null;
		CFBamRoleDefByUNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredScopeId( ScopeId );
		key.setRequiredName( Name );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<ICFBamRoleDefObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getBuff().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<ICFBamRoleDefObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	public ICFBamRoleDefObj readCachedRoleDefByUDefIdx( long TenantId,
		long ScopeId,
		Long DefSchemaTenantId,
		Long DefSchemaId,
		String Name )
	{
		ICFBamRoleDefObj obj = null;
		CFBamRoleDefByUDefIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUDefIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredScopeId( ScopeId );
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		key.setRequiredName( Name );
		if( indexByUDefIdx != null ) {
			if( indexByUDefIdx.containsKey( key ) ) {
				obj = indexByUDefIdx.get( key );
			}
			else {
				Iterator<ICFBamRoleDefObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getBuff().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<ICFBamRoleDefObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	public List<ICFBamRoleDefObj> readCachedRoleDefByRoleDefTentIdx( long TenantId )
	{
		final String S_ProcName = "readCachedRoleDefByRoleDefTentIdx";
		CFBamRoleDefByRoleDefTentIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newRoleDefTentIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<ICFBamRoleDefObj> arrayList = new ArrayList<ICFBamRoleDefObj>();
		if( indexByRoleDefTentIdx != null ) {
			Map<CFBamRoleDefPKey, ICFBamRoleDefObj> dict;
			if( indexByRoleDefTentIdx.containsKey( key ) ) {
				dict = indexByRoleDefTentIdx.get( key );
				int len = dict.size();
				ICFBamRoleDefObj arr[] = new ICFBamRoleDefObj[len];
				Iterator<ICFBamRoleDefObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ICFBamRoleDefObj obj;
			Iterator<ICFBamRoleDefObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamRoleDefObj> cmp = new Comparator<ICFBamRoleDefObj>() {
			public int compare( ICFBamRoleDefObj lhs, ICFBamRoleDefObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamRoleDefPKey lhsPKey = lhs.getPKey();
					CFBamRoleDefPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFBamRoleDefObj> readCachedRoleDefByScopeIdx( long TenantId,
		long ScopeId )
	{
		final String S_ProcName = "readCachedRoleDefByScopeIdx";
		CFBamRoleDefByScopeIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newScopeIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredScopeId( ScopeId );
		ArrayList<ICFBamRoleDefObj> arrayList = new ArrayList<ICFBamRoleDefObj>();
		if( indexByScopeIdx != null ) {
			Map<CFBamRoleDefPKey, ICFBamRoleDefObj> dict;
			if( indexByScopeIdx.containsKey( key ) ) {
				dict = indexByScopeIdx.get( key );
				int len = dict.size();
				ICFBamRoleDefObj arr[] = new ICFBamRoleDefObj[len];
				Iterator<ICFBamRoleDefObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ICFBamRoleDefObj obj;
			Iterator<ICFBamRoleDefObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamRoleDefObj> cmp = new Comparator<ICFBamRoleDefObj>() {
			public int compare( ICFBamRoleDefObj lhs, ICFBamRoleDefObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamRoleDefPKey lhsPKey = lhs.getPKey();
					CFBamRoleDefPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFBamRoleDefObj> readCachedRoleDefByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "readCachedRoleDefByDefSchemaIdx";
		CFBamRoleDefByDefSchemaIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		ArrayList<ICFBamRoleDefObj> arrayList = new ArrayList<ICFBamRoleDefObj>();
		if( indexByDefSchemaIdx != null ) {
			Map<CFBamRoleDefPKey, ICFBamRoleDefObj> dict;
			if( indexByDefSchemaIdx.containsKey( key ) ) {
				dict = indexByDefSchemaIdx.get( key );
				int len = dict.size();
				ICFBamRoleDefObj arr[] = new ICFBamRoleDefObj[len];
				Iterator<ICFBamRoleDefObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ICFBamRoleDefObj obj;
			Iterator<ICFBamRoleDefObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamRoleDefObj> cmp = new Comparator<ICFBamRoleDefObj>() {
			public int compare( ICFBamRoleDefObj lhs, ICFBamRoleDefObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamRoleDefPKey lhsPKey = lhs.getPKey();
					CFBamRoleDefPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public void deepDisposeRoleDefByIdIdx( long TenantId,
		long Id )
	{
		ICFBamRoleDefObj obj = readCachedRoleDefByIdIdx( TenantId,
				Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeRoleDefByUNameIdx( long TenantId,
		long ScopeId,
		String Name )
	{
		ICFBamRoleDefObj obj = readCachedRoleDefByUNameIdx( TenantId,
				ScopeId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeRoleDefByUDefIdx( long TenantId,
		long ScopeId,
		Long DefSchemaTenantId,
		Long DefSchemaId,
		String Name )
	{
		ICFBamRoleDefObj obj = readCachedRoleDefByUDefIdx( TenantId,
				ScopeId,
				DefSchemaTenantId,
				DefSchemaId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeRoleDefByRoleDefTentIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeRoleDefByRoleDefTentIdx";
		ICFBamRoleDefObj obj;
		List<ICFBamRoleDefObj> arrayList = readCachedRoleDefByRoleDefTentIdx( TenantId );
		if( arrayList != null )  {
			Iterator<ICFBamRoleDefObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeRoleDefByScopeIdx( long TenantId,
		long ScopeId )
	{
		final String S_ProcName = "deepDisposeRoleDefByScopeIdx";
		ICFBamRoleDefObj obj;
		List<ICFBamRoleDefObj> arrayList = readCachedRoleDefByScopeIdx( TenantId,
				ScopeId );
		if( arrayList != null )  {
			Iterator<ICFBamRoleDefObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeRoleDefByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "deepDisposeRoleDefByDefSchemaIdx";
		ICFBamRoleDefObj obj;
		List<ICFBamRoleDefObj> arrayList = readCachedRoleDefByDefSchemaIdx( DefSchemaTenantId,
				DefSchemaId );
		if( arrayList != null )  {
			Iterator<ICFBamRoleDefObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public ICFBamRoleDefObj updateRoleDef( ICFBamRoleDefObj Obj ) {
		ICFBamRoleDefObj obj = Obj;
		((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().updateRoleDef( schema.getAuthorization(),
			Obj.getRoleDefBuff() );
		if( Obj.getClassCode().equals( "a88d" ) ) {
			obj = (ICFBamRoleDefObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	public void deleteRoleDef( ICFBamRoleDefObj Obj ) {
		ICFBamRoleDefObj obj = Obj;
		((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().deleteRoleDef( schema.getAuthorization(),
			obj.getRoleDefBuff() );
		Obj.forget();
	}

	public void deleteRoleDefByIdIdx( long TenantId,
		long Id )
	{
		CFBamRoleDefPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		ICFBamRoleDefObj obj = readRoleDef( pkey );
		if( obj != null ) {
			ICFBamRoleDefEditObj editObj = (ICFBamRoleDefEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ICFBamRoleDefEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeRoleDefByIdIdx( TenantId,
				Id );
	}

	public void deleteRoleDefByUNameIdx( long TenantId,
		long ScopeId,
		String Name )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< CFBamRoleDefByUNameIdxKey,
				ICFBamRoleDefObj >();
		}
		CFBamRoleDefByUNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredScopeId( ScopeId );
		key.setRequiredName( Name );
		ICFBamRoleDefObj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().deleteRoleDefByUNameIdx( schema.getAuthorization(),
				TenantId,
				ScopeId,
				Name );
			obj.forget();
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().deleteRoleDefByUNameIdx( schema.getAuthorization(),
				TenantId,
				ScopeId,
				Name );
		}
		deepDisposeRoleDefByUNameIdx( TenantId,
				ScopeId,
				Name );
	}

	public void deleteRoleDefByUDefIdx( long TenantId,
		long ScopeId,
		Long DefSchemaTenantId,
		Long DefSchemaId,
		String Name )
	{
		if( indexByUDefIdx == null ) {
			indexByUDefIdx = new HashMap< CFBamRoleDefByUDefIdxKey,
				ICFBamRoleDefObj >();
		}
		CFBamRoleDefByUDefIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newUDefIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredScopeId( ScopeId );
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		key.setRequiredName( Name );
		ICFBamRoleDefObj obj = null;
		if( indexByUDefIdx.containsKey( key ) ) {
			obj = indexByUDefIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().deleteRoleDefByUDefIdx( schema.getAuthorization(),
				TenantId,
				ScopeId,
				DefSchemaTenantId,
				DefSchemaId,
				Name );
			obj.forget();
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().deleteRoleDefByUDefIdx( schema.getAuthorization(),
				TenantId,
				ScopeId,
				DefSchemaTenantId,
				DefSchemaId,
				Name );
		}
		deepDisposeRoleDefByUDefIdx( TenantId,
				ScopeId,
				DefSchemaTenantId,
				DefSchemaId,
				Name );
	}

	public void deleteRoleDefByRoleDefTentIdx( long TenantId )
	{
		CFBamRoleDefByRoleDefTentIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newRoleDefTentIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByRoleDefTentIdx == null ) {
			indexByRoleDefTentIdx = new HashMap< CFBamRoleDefByRoleDefTentIdxKey,
				Map< CFBamRoleDefPKey, ICFBamRoleDefObj > >();
		}
		if( indexByRoleDefTentIdx.containsKey( key ) ) {
			Map<CFBamRoleDefPKey, ICFBamRoleDefObj> dict = indexByRoleDefTentIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().deleteRoleDefByRoleDefTentIdx( schema.getAuthorization(),
				TenantId );
			Iterator<ICFBamRoleDefObj> iter = dict.values().iterator();
			ICFBamRoleDefObj obj;
			List<ICFBamRoleDefObj> toForget = new LinkedList<ICFBamRoleDefObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByRoleDefTentIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().deleteRoleDefByRoleDefTentIdx( schema.getAuthorization(),
				TenantId );
		}
		deepDisposeRoleDefByRoleDefTentIdx( TenantId );
	}

	public void deleteRoleDefByScopeIdx( long TenantId,
		long ScopeId )
	{
		CFBamRoleDefByScopeIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newScopeIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredScopeId( ScopeId );
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< CFBamRoleDefByScopeIdxKey,
				Map< CFBamRoleDefPKey, ICFBamRoleDefObj > >();
		}
		if( indexByScopeIdx.containsKey( key ) ) {
			Map<CFBamRoleDefPKey, ICFBamRoleDefObj> dict = indexByScopeIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().deleteRoleDefByScopeIdx( schema.getAuthorization(),
				TenantId,
				ScopeId );
			Iterator<ICFBamRoleDefObj> iter = dict.values().iterator();
			ICFBamRoleDefObj obj;
			List<ICFBamRoleDefObj> toForget = new LinkedList<ICFBamRoleDefObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByScopeIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().deleteRoleDefByScopeIdx( schema.getAuthorization(),
				TenantId,
				ScopeId );
		}
		deepDisposeRoleDefByScopeIdx( TenantId,
				ScopeId );
	}

	public void deleteRoleDefByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		CFBamRoleDefByDefSchemaIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryRoleDef().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		if( indexByDefSchemaIdx == null ) {
			indexByDefSchemaIdx = new HashMap< CFBamRoleDefByDefSchemaIdxKey,
				Map< CFBamRoleDefPKey, ICFBamRoleDefObj > >();
		}
		if( indexByDefSchemaIdx.containsKey( key ) ) {
			Map<CFBamRoleDefPKey, ICFBamRoleDefObj> dict = indexByDefSchemaIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().deleteRoleDefByDefSchemaIdx( schema.getAuthorization(),
				DefSchemaTenantId,
				DefSchemaId );
			Iterator<ICFBamRoleDefObj> iter = dict.values().iterator();
			ICFBamRoleDefObj obj;
			List<ICFBamRoleDefObj> toForget = new LinkedList<ICFBamRoleDefObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByDefSchemaIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableRoleDef().deleteRoleDefByDefSchemaIdx( schema.getAuthorization(),
				DefSchemaTenantId,
				DefSchemaId );
		}
		deepDisposeRoleDefByDefSchemaIdx( DefSchemaTenantId,
				DefSchemaId );
	}
}
