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

public class CFBamEnumTagTableObj
	implements ICFBamEnumTagTableObj
{
	protected ICFBamSchemaObj schema;
	private Map<CFBamEnumTagPKey, ICFBamEnumTagObj> members;
	private Map<CFBamEnumTagPKey, ICFBamEnumTagObj> allEnumTag;
	private Map< CFBamEnumTagByEnumTagTenantIdxKey,
		Map<CFBamEnumTagPKey, ICFBamEnumTagObj > > indexByEnumTagTenantIdx;
	private Map< CFBamEnumTagByEnumIdxKey,
		Map<CFBamEnumTagPKey, ICFBamEnumTagObj > > indexByEnumIdx;
	private Map< CFBamEnumTagByDefSchemaIdxKey,
		Map<CFBamEnumTagPKey, ICFBamEnumTagObj > > indexByDefSchemaIdx;
	private Map< CFBamEnumTagByEnumNameIdxKey,
		ICFBamEnumTagObj > indexByEnumNameIdx;
	private Map< CFBamEnumTagByPrevIdxKey,
		Map<CFBamEnumTagPKey, ICFBamEnumTagObj > > indexByPrevIdx;
	private Map< CFBamEnumTagByNextIdxKey,
		Map<CFBamEnumTagPKey, ICFBamEnumTagObj > > indexByNextIdx;
	public static String TABLE_NAME = "EnumTag";
	public static String TABLE_DBNAME = "enum_tag";

	public CFBamEnumTagTableObj() {
		schema = null;
		members = new HashMap<CFBamEnumTagPKey, ICFBamEnumTagObj>();
		allEnumTag = null;
		indexByEnumTagTenantIdx = null;
		indexByEnumIdx = null;
		indexByDefSchemaIdx = null;
		indexByEnumNameIdx = null;
		indexByPrevIdx = null;
		indexByNextIdx = null;
	}

	public CFBamEnumTagTableObj( ICFBamSchemaObj argSchema ) {
		schema = (ICFBamSchemaObj)argSchema;
		members = new HashMap<CFBamEnumTagPKey, ICFBamEnumTagObj>();
		allEnumTag = null;
		indexByEnumTagTenantIdx = null;
		indexByEnumIdx = null;
		indexByDefSchemaIdx = null;
		indexByEnumNameIdx = null;
		indexByPrevIdx = null;
		indexByNextIdx = null;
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
		allEnumTag = null;
		indexByEnumTagTenantIdx = null;
		indexByEnumIdx = null;
		indexByDefSchemaIdx = null;
		indexByEnumNameIdx = null;
		indexByPrevIdx = null;
		indexByNextIdx = null;
		List<ICFBamEnumTagObj> toForget = new LinkedList<ICFBamEnumTagObj>();
		ICFBamEnumTagObj cur = null;
		Iterator<ICFBamEnumTagObj> iter = members.values().iterator();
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
	 *	CFBamEnumTagObj.
	 */
	public ICFBamEnumTagObj newInstance() {
		ICFBamEnumTagObj inst = new CFBamEnumTagObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFBamEnumTagObj.
	 */
	public ICFBamEnumTagEditObj newEditInstance( ICFBamEnumTagObj orig ) {
		ICFBamEnumTagEditObj edit = new CFBamEnumTagEditObj( orig );
		return( edit );
	}

	public ICFBamEnumTagObj realiseEnumTag( ICFBamEnumTagObj Obj ) {
		ICFBamEnumTagObj obj = Obj;
		CFBamEnumTagPKey pkey = obj.getPKey();
		ICFBamEnumTagObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ICFBamEnumTagObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByEnumTagTenantIdx != null ) {
				CFBamEnumTagByEnumTagTenantIdxKey keyEnumTagTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumTagTenantIdxKey();
				keyEnumTagTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapEnumTagTenantIdx = indexByEnumTagTenantIdx.get( keyEnumTagTenantIdx );
				if( mapEnumTagTenantIdx != null ) {
					mapEnumTagTenantIdx.remove( keepObj.getPKey() );
					if( mapEnumTagTenantIdx.size() <= 0 ) {
						indexByEnumTagTenantIdx.remove( keyEnumTagTenantIdx );
					}
				}
			}

			if( indexByEnumIdx != null ) {
				CFBamEnumTagByEnumIdxKey keyEnumIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumIdxKey();
				keyEnumIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyEnumIdx.setRequiredEnumId( keepObj.getRequiredEnumId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapEnumIdx = indexByEnumIdx.get( keyEnumIdx );
				if( mapEnumIdx != null ) {
					mapEnumIdx.remove( keepObj.getPKey() );
					if( mapEnumIdx.size() <= 0 ) {
						indexByEnumIdx.remove( keyEnumIdx );
					}
				}
			}

			if( indexByDefSchemaIdx != null ) {
				CFBamEnumTagByDefSchemaIdxKey keyDefSchemaIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					mapDefSchemaIdx.remove( keepObj.getPKey() );
					if( mapDefSchemaIdx.size() <= 0 ) {
						indexByDefSchemaIdx.remove( keyDefSchemaIdx );
					}
				}
			}

			if( indexByEnumNameIdx != null ) {
				CFBamEnumTagByEnumNameIdxKey keyEnumNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumNameIdxKey();
				keyEnumNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyEnumNameIdx.setRequiredEnumId( keepObj.getRequiredEnumId() );
				keyEnumNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByEnumNameIdx.remove( keyEnumNameIdx );
			}

			if( indexByPrevIdx != null ) {
				CFBamEnumTagByPrevIdxKey keyPrevIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPrevIdxKey();
				keyPrevIdx.setOptionalPrevTenantId( keepObj.getOptionalPrevTenantId() );
				keyPrevIdx.setOptionalPrevId( keepObj.getOptionalPrevId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapPrevIdx = indexByPrevIdx.get( keyPrevIdx );
				if( mapPrevIdx != null ) {
					mapPrevIdx.remove( keepObj.getPKey() );
					if( mapPrevIdx.size() <= 0 ) {
						indexByPrevIdx.remove( keyPrevIdx );
					}
				}
			}

			if( indexByNextIdx != null ) {
				CFBamEnumTagByNextIdxKey keyNextIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newNextIdxKey();
				keyNextIdx.setOptionalNextTenantId( keepObj.getOptionalNextTenantId() );
				keyNextIdx.setOptionalNextId( keepObj.getOptionalNextId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapNextIdx = indexByNextIdx.get( keyNextIdx );
				if( mapNextIdx != null ) {
					mapNextIdx.remove( keepObj.getPKey() );
					if( mapNextIdx.size() <= 0 ) {
						indexByNextIdx.remove( keyNextIdx );
					}
				}
			}

			keepObj.setBuff( Obj.getBuff() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByEnumTagTenantIdx != null ) {
				CFBamEnumTagByEnumTagTenantIdxKey keyEnumTagTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumTagTenantIdxKey();
				keyEnumTagTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapEnumTagTenantIdx = indexByEnumTagTenantIdx.get( keyEnumTagTenantIdx );
				if( mapEnumTagTenantIdx != null ) {
					mapEnumTagTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEnumIdx != null ) {
				CFBamEnumTagByEnumIdxKey keyEnumIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumIdxKey();
				keyEnumIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyEnumIdx.setRequiredEnumId( keepObj.getRequiredEnumId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapEnumIdx = indexByEnumIdx.get( keyEnumIdx );
				if( mapEnumIdx != null ) {
					mapEnumIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDefSchemaIdx != null ) {
				CFBamEnumTagByDefSchemaIdxKey keyDefSchemaIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					mapDefSchemaIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEnumNameIdx != null ) {
				CFBamEnumTagByEnumNameIdxKey keyEnumNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumNameIdxKey();
				keyEnumNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyEnumNameIdx.setRequiredEnumId( keepObj.getRequiredEnumId() );
				keyEnumNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByEnumNameIdx.put( keyEnumNameIdx, keepObj );
			}

			if( indexByPrevIdx != null ) {
				CFBamEnumTagByPrevIdxKey keyPrevIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPrevIdxKey();
				keyPrevIdx.setOptionalPrevTenantId( keepObj.getOptionalPrevTenantId() );
				keyPrevIdx.setOptionalPrevId( keepObj.getOptionalPrevId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapPrevIdx = indexByPrevIdx.get( keyPrevIdx );
				if( mapPrevIdx != null ) {
					mapPrevIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNextIdx != null ) {
				CFBamEnumTagByNextIdxKey keyNextIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newNextIdxKey();
				keyNextIdx.setOptionalNextTenantId( keepObj.getOptionalNextTenantId() );
				keyNextIdx.setOptionalNextId( keepObj.getOptionalNextId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapNextIdx = indexByNextIdx.get( keyNextIdx );
				if( mapNextIdx != null ) {
					mapNextIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allEnumTag != null ) {
				allEnumTag.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allEnumTag != null ) {
				allEnumTag.put( keepObj.getPKey(), keepObj );
			}

			if( indexByEnumTagTenantIdx != null ) {
				CFBamEnumTagByEnumTagTenantIdxKey keyEnumTagTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumTagTenantIdxKey();
				keyEnumTagTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapEnumTagTenantIdx = indexByEnumTagTenantIdx.get( keyEnumTagTenantIdx );
				if( mapEnumTagTenantIdx != null ) {
					mapEnumTagTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEnumIdx != null ) {
				CFBamEnumTagByEnumIdxKey keyEnumIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumIdxKey();
				keyEnumIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyEnumIdx.setRequiredEnumId( keepObj.getRequiredEnumId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapEnumIdx = indexByEnumIdx.get( keyEnumIdx );
				if( mapEnumIdx != null ) {
					mapEnumIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDefSchemaIdx != null ) {
				CFBamEnumTagByDefSchemaIdxKey keyDefSchemaIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					mapDefSchemaIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEnumNameIdx != null ) {
				CFBamEnumTagByEnumNameIdxKey keyEnumNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumNameIdxKey();
				keyEnumNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyEnumNameIdx.setRequiredEnumId( keepObj.getRequiredEnumId() );
				keyEnumNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByEnumNameIdx.put( keyEnumNameIdx, keepObj );
			}

			if( indexByPrevIdx != null ) {
				CFBamEnumTagByPrevIdxKey keyPrevIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPrevIdxKey();
				keyPrevIdx.setOptionalPrevTenantId( keepObj.getOptionalPrevTenantId() );
				keyPrevIdx.setOptionalPrevId( keepObj.getOptionalPrevId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapPrevIdx = indexByPrevIdx.get( keyPrevIdx );
				if( mapPrevIdx != null ) {
					mapPrevIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNextIdx != null ) {
				CFBamEnumTagByNextIdxKey keyNextIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newNextIdxKey();
				keyNextIdx.setOptionalNextTenantId( keepObj.getOptionalNextTenantId() );
				keyNextIdx.setOptionalNextId( keepObj.getOptionalNextId() );
				Map<CFBamEnumTagPKey, ICFBamEnumTagObj > mapNextIdx = indexByNextIdx.get( keyNextIdx );
				if( mapNextIdx != null ) {
					mapNextIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	public ICFBamEnumTagObj createEnumTag( ICFBamEnumTagObj Obj ) {
		ICFBamEnumTagObj obj = Obj;
		CFBamEnumTagBuff buff = obj.getEnumTagBuff();
		((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().createEnumTag(
			schema.getAuthorization(),
			buff );
		obj.copyBuffToPKey();
		obj = obj.realise();
		ICFBamEnumTagObj prev = obj.getOptionalLookupPrev();
		if( prev != null ) {
			prev.read( true );
		}
		obj.endEdit();
		return( obj );
	}

	public ICFBamEnumTagObj readEnumTag( CFBamEnumTagPKey pkey ) {
		return( readEnumTag( pkey, false ) );
	}

	public ICFBamEnumTagObj readEnumTag( CFBamEnumTagPKey pkey, boolean forceRead ) {
		ICFBamEnumTagObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			CFBamEnumTagBuff readBuff = ((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().readDerivedByIdIdx( schema.getAuthorization(),
				pkey.getRequiredTenantId(),
				pkey.getRequiredId() );
			if( readBuff != null ) {
				obj = schema.getEnumTagTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey() );
				obj.setBuff( readBuff );
				obj = (ICFBamEnumTagObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFBamEnumTagObj readCachedEnumTag( CFBamEnumTagPKey pkey ) {
		ICFBamEnumTagObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	public void reallyDeepDisposeEnumTag( ICFBamEnumTagObj obj )
	{
		final String S_ProcName = "CFBamEnumTagTableObj.reallyDeepDisposeEnumTag() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		CFBamEnumTagPKey pkey = obj.getPKey();
		ICFBamEnumTagObj existing = readCachedEnumTag( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		CFBamEnumTagByEnumTagTenantIdxKey keyEnumTagTenantIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumTagTenantIdxKey();
		keyEnumTagTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFBamEnumTagByEnumIdxKey keyEnumIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumIdxKey();
		keyEnumIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyEnumIdx.setRequiredEnumId( existing.getRequiredEnumId() );

		CFBamEnumTagByDefSchemaIdxKey keyDefSchemaIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newDefSchemaIdxKey();
		keyDefSchemaIdx.setOptionalDefSchemaTenantId( existing.getOptionalDefSchemaTenantId() );
		keyDefSchemaIdx.setOptionalDefSchemaId( existing.getOptionalDefSchemaId() );

		CFBamEnumTagByEnumNameIdxKey keyEnumNameIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumNameIdxKey();
		keyEnumNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyEnumNameIdx.setRequiredEnumId( existing.getRequiredEnumId() );
		keyEnumNameIdx.setRequiredName( existing.getRequiredName() );

		CFBamEnumTagByPrevIdxKey keyPrevIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPrevIdxKey();
		keyPrevIdx.setOptionalPrevTenantId( existing.getOptionalPrevTenantId() );
		keyPrevIdx.setOptionalPrevId( existing.getOptionalPrevId() );

		CFBamEnumTagByNextIdxKey keyNextIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newNextIdxKey();
		keyNextIdx.setOptionalNextTenantId( existing.getOptionalNextTenantId() );
		keyNextIdx.setOptionalNextId( existing.getOptionalNextId() );



		if( indexByEnumTagTenantIdx != null ) {
			if( indexByEnumTagTenantIdx.containsKey( keyEnumTagTenantIdx ) ) {
				indexByEnumTagTenantIdx.get( keyEnumTagTenantIdx ).remove( pkey );
				if( indexByEnumTagTenantIdx.get( keyEnumTagTenantIdx ).size() <= 0 ) {
					indexByEnumTagTenantIdx.remove( keyEnumTagTenantIdx );
				}
			}
		}

		if( indexByEnumIdx != null ) {
			if( indexByEnumIdx.containsKey( keyEnumIdx ) ) {
				indexByEnumIdx.get( keyEnumIdx ).remove( pkey );
				if( indexByEnumIdx.get( keyEnumIdx ).size() <= 0 ) {
					indexByEnumIdx.remove( keyEnumIdx );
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

		if( indexByEnumNameIdx != null ) {
			indexByEnumNameIdx.remove( keyEnumNameIdx );
		}

		if( indexByPrevIdx != null ) {
			if( indexByPrevIdx.containsKey( keyPrevIdx ) ) {
				indexByPrevIdx.get( keyPrevIdx ).remove( pkey );
				if( indexByPrevIdx.get( keyPrevIdx ).size() <= 0 ) {
					indexByPrevIdx.remove( keyPrevIdx );
				}
			}
		}

		if( indexByNextIdx != null ) {
			if( indexByNextIdx.containsKey( keyNextIdx ) ) {
				indexByNextIdx.get( keyNextIdx ).remove( pkey );
				if( indexByNextIdx.get( keyNextIdx ).size() <= 0 ) {
					indexByNextIdx.remove( keyNextIdx );
				}
			}
		}


	}
	public void deepDisposeEnumTag( CFBamEnumTagPKey pkey ) {
		ICFBamEnumTagObj obj = readCachedEnumTag( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFBamEnumTagObj lockEnumTag( CFBamEnumTagPKey pkey ) {
		ICFBamEnumTagObj locked = null;
		CFBamEnumTagBuff lockBuff = ((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().lockDerived( schema.getAuthorization(), pkey );
		if( lockBuff != null ) {
				locked = schema.getEnumTagTableObj().newInstance();
			locked.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey() );
			locked.setBuff( lockBuff );
			locked = (ICFBamEnumTagObj)locked.realise();
		}
		else {
			throw new CFLibCollisionDetectedException( getClass(), "lockEnumTag", pkey );
		}
		return( locked );
	}

	public List<ICFBamEnumTagObj> readAllEnumTag() {
		return( readAllEnumTag( false ) );
	}

	public List<ICFBamEnumTagObj> readAllEnumTag( boolean forceRead ) {
		final String S_ProcName = "readAllEnumTag";
		if( ( allEnumTag == null ) || forceRead ) {
			Map<CFBamEnumTagPKey, ICFBamEnumTagObj> map = new HashMap<CFBamEnumTagPKey,ICFBamEnumTagObj>();
			allEnumTag = map;
			CFBamEnumTagBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().readAllDerived( schema.getAuthorization() );
			CFBamEnumTagBuff buff;
			ICFBamEnumTagObj obj;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey() );
				obj.setBuff( buff );
				ICFBamEnumTagObj realised = (ICFBamEnumTagObj)obj.realise();
			}
		}
		int len = allEnumTag.size();
		ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
		Iterator<ICFBamEnumTagObj> valIter = allEnumTag.values().iterator();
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
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamEnumTagObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFBamEnumTagObj> readCachedAllEnumTag() {
		final String S_ProcName = "readCachedAllEnumTag";
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>();
		if( allEnumTag != null ) {
			int len = allEnumTag.size();
			ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
			Iterator<ICFBamEnumTagObj> valIter = allEnumTag.values().iterator();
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
		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFBamEnumTagObj readEnumTagByIdIdx( long TenantId,
		long Id )
	{
		return( readEnumTagByIdIdx( TenantId,
			Id,
			false ) );
	}

	public ICFBamEnumTagObj readEnumTagByIdIdx( long TenantId,
		long Id, boolean forceRead )
	{
		CFBamEnumTagPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		ICFBamEnumTagObj obj = readEnumTag( pkey, forceRead );
		return( obj );
	}

	public List<ICFBamEnumTagObj> readEnumTagByEnumTagTenantIdx( long TenantId )
	{
		return( readEnumTagByEnumTagTenantIdx( TenantId,
			false ) );
	}

	public List<ICFBamEnumTagObj> readEnumTagByEnumTagTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readEnumTagByEnumTagTenantIdx";
		CFBamEnumTagByEnumTagTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumTagTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict;
		if( indexByEnumTagTenantIdx == null ) {
			indexByEnumTagTenantIdx = new HashMap< CFBamEnumTagByEnumTagTenantIdxKey,
				Map< CFBamEnumTagPKey, ICFBamEnumTagObj > >();
		}
		if( ( ! forceRead ) && indexByEnumTagTenantIdx.containsKey( key ) ) {
			dict = indexByEnumTagTenantIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamEnumTagPKey, ICFBamEnumTagObj>();
			ICFBamEnumTagObj obj;
			CFBamEnumTagBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().readDerivedByEnumTagTenantIdx( schema.getAuthorization(),
				TenantId );
			CFBamEnumTagBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getEnumTagTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey() );
				obj.setBuff( buff );
				ICFBamEnumTagObj realised = (ICFBamEnumTagObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByEnumTagTenantIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
		Iterator<ICFBamEnumTagObj> valIter = dict.values().iterator();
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
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamEnumTagObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFBamEnumTagObj> readEnumTagByEnumIdx( long TenantId,
		long EnumId )
	{
		return( readEnumTagByEnumIdx( TenantId,
			EnumId,
			false ) );
	}

	public List<ICFBamEnumTagObj> readEnumTagByEnumIdx( long TenantId,
		long EnumId,
		boolean forceRead )
	{
		final String S_ProcName = "readEnumTagByEnumIdx";
		CFBamEnumTagByEnumIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredEnumId( EnumId );
		Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict;
		if( indexByEnumIdx == null ) {
			indexByEnumIdx = new HashMap< CFBamEnumTagByEnumIdxKey,
				Map< CFBamEnumTagPKey, ICFBamEnumTagObj > >();
		}
		if( ( ! forceRead ) && indexByEnumIdx.containsKey( key ) ) {
			dict = indexByEnumIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamEnumTagPKey, ICFBamEnumTagObj>();
			ICFBamEnumTagObj obj;
			CFBamEnumTagBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().readDerivedByEnumIdx( schema.getAuthorization(),
				TenantId,
				EnumId );
			CFBamEnumTagBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getEnumTagTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey() );
				obj.setBuff( buff );
				ICFBamEnumTagObj realised = (ICFBamEnumTagObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByEnumIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
		Iterator<ICFBamEnumTagObj> valIter = dict.values().iterator();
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
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamEnumTagObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFBamEnumTagObj> readEnumTagByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		return( readEnumTagByDefSchemaIdx( DefSchemaTenantId,
			DefSchemaId,
			false ) );
	}

	public List<ICFBamEnumTagObj> readEnumTagByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId,
		boolean forceRead )
	{
		final String S_ProcName = "readEnumTagByDefSchemaIdx";
		CFBamEnumTagByDefSchemaIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict;
		if( indexByDefSchemaIdx == null ) {
			indexByDefSchemaIdx = new HashMap< CFBamEnumTagByDefSchemaIdxKey,
				Map< CFBamEnumTagPKey, ICFBamEnumTagObj > >();
		}
		if( ( ! forceRead ) && indexByDefSchemaIdx.containsKey( key ) ) {
			dict = indexByDefSchemaIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamEnumTagPKey, ICFBamEnumTagObj>();
			ICFBamEnumTagObj obj;
			CFBamEnumTagBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().readDerivedByDefSchemaIdx( schema.getAuthorization(),
				DefSchemaTenantId,
				DefSchemaId );
			CFBamEnumTagBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getEnumTagTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey() );
				obj.setBuff( buff );
				ICFBamEnumTagObj realised = (ICFBamEnumTagObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByDefSchemaIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
		Iterator<ICFBamEnumTagObj> valIter = dict.values().iterator();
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
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamEnumTagObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFBamEnumTagObj readEnumTagByEnumNameIdx( long TenantId,
		long EnumId,
		String Name )
	{
		return( readEnumTagByEnumNameIdx( TenantId,
			EnumId,
			Name,
			false ) );
	}

	public ICFBamEnumTagObj readEnumTagByEnumNameIdx( long TenantId,
		long EnumId,
		String Name, boolean forceRead )
	{
		if( indexByEnumNameIdx == null ) {
			indexByEnumNameIdx = new HashMap< CFBamEnumTagByEnumNameIdxKey,
				ICFBamEnumTagObj >();
		}
		CFBamEnumTagByEnumNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredEnumId( EnumId );
		key.setRequiredName( Name );
		ICFBamEnumTagObj obj = null;
		if( ( ! forceRead ) && indexByEnumNameIdx.containsKey( key ) ) {
			obj = indexByEnumNameIdx.get( key );
		}
		else {
			CFBamEnumTagBuff buff = ((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().readDerivedByEnumNameIdx( schema.getAuthorization(),
				TenantId,
				EnumId,
				Name );
			if( buff != null ) {
				obj = schema.getEnumTagTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey() );
				obj.setBuff( buff );
				obj = (ICFBamEnumTagObj)obj.realise();
			}
		}
		return( obj );
	}

	public List<ICFBamEnumTagObj> readEnumTagByPrevIdx( Long PrevTenantId,
		Long PrevId )
	{
		return( readEnumTagByPrevIdx( PrevTenantId,
			PrevId,
			false ) );
	}

	public List<ICFBamEnumTagObj> readEnumTagByPrevIdx( Long PrevTenantId,
		Long PrevId,
		boolean forceRead )
	{
		final String S_ProcName = "readEnumTagByPrevIdx";
		CFBamEnumTagByPrevIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPrevIdxKey();
		key.setOptionalPrevTenantId( PrevTenantId );
		key.setOptionalPrevId( PrevId );
		Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict;
		if( indexByPrevIdx == null ) {
			indexByPrevIdx = new HashMap< CFBamEnumTagByPrevIdxKey,
				Map< CFBamEnumTagPKey, ICFBamEnumTagObj > >();
		}
		if( ( ! forceRead ) && indexByPrevIdx.containsKey( key ) ) {
			dict = indexByPrevIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamEnumTagPKey, ICFBamEnumTagObj>();
			ICFBamEnumTagObj obj;
			CFBamEnumTagBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().readDerivedByPrevIdx( schema.getAuthorization(),
				PrevTenantId,
				PrevId );
			CFBamEnumTagBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getEnumTagTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey() );
				obj.setBuff( buff );
				ICFBamEnumTagObj realised = (ICFBamEnumTagObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByPrevIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
		Iterator<ICFBamEnumTagObj> valIter = dict.values().iterator();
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
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamEnumTagObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFBamEnumTagObj> readEnumTagByNextIdx( Long NextTenantId,
		Long NextId )
	{
		return( readEnumTagByNextIdx( NextTenantId,
			NextId,
			false ) );
	}

	public List<ICFBamEnumTagObj> readEnumTagByNextIdx( Long NextTenantId,
		Long NextId,
		boolean forceRead )
	{
		final String S_ProcName = "readEnumTagByNextIdx";
		CFBamEnumTagByNextIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newNextIdxKey();
		key.setOptionalNextTenantId( NextTenantId );
		key.setOptionalNextId( NextId );
		Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict;
		if( indexByNextIdx == null ) {
			indexByNextIdx = new HashMap< CFBamEnumTagByNextIdxKey,
				Map< CFBamEnumTagPKey, ICFBamEnumTagObj > >();
		}
		if( ( ! forceRead ) && indexByNextIdx.containsKey( key ) ) {
			dict = indexByNextIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamEnumTagPKey, ICFBamEnumTagObj>();
			ICFBamEnumTagObj obj;
			CFBamEnumTagBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().readDerivedByNextIdx( schema.getAuthorization(),
				NextTenantId,
				NextId );
			CFBamEnumTagBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getEnumTagTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey() );
				obj.setBuff( buff );
				ICFBamEnumTagObj realised = (ICFBamEnumTagObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByNextIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
		Iterator<ICFBamEnumTagObj> valIter = dict.values().iterator();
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
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamEnumTagObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFBamEnumTagObj readCachedEnumTagByIdIdx( long TenantId,
		long Id )
	{
		ICFBamEnumTagObj obj = null;
		CFBamEnumTagPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		obj = readCachedEnumTag( pkey );
		return( obj );
	}

	public List<ICFBamEnumTagObj> readCachedEnumTagByEnumTagTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedEnumTagByEnumTagTenantIdx";
		CFBamEnumTagByEnumTagTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumTagTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>();
		if( indexByEnumTagTenantIdx != null ) {
			Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict;
			if( indexByEnumTagTenantIdx.containsKey( key ) ) {
				dict = indexByEnumTagTenantIdx.get( key );
				int len = dict.size();
				ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
				Iterator<ICFBamEnumTagObj> valIter = dict.values().iterator();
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
			ICFBamEnumTagObj obj;
			Iterator<ICFBamEnumTagObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFBamEnumTagObj> readCachedEnumTagByEnumIdx( long TenantId,
		long EnumId )
	{
		final String S_ProcName = "readCachedEnumTagByEnumIdx";
		CFBamEnumTagByEnumIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredEnumId( EnumId );
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>();
		if( indexByEnumIdx != null ) {
			Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict;
			if( indexByEnumIdx.containsKey( key ) ) {
				dict = indexByEnumIdx.get( key );
				int len = dict.size();
				ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
				Iterator<ICFBamEnumTagObj> valIter = dict.values().iterator();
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
			ICFBamEnumTagObj obj;
			Iterator<ICFBamEnumTagObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFBamEnumTagObj> readCachedEnumTagByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "readCachedEnumTagByDefSchemaIdx";
		CFBamEnumTagByDefSchemaIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>();
		if( indexByDefSchemaIdx != null ) {
			Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict;
			if( indexByDefSchemaIdx.containsKey( key ) ) {
				dict = indexByDefSchemaIdx.get( key );
				int len = dict.size();
				ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
				Iterator<ICFBamEnumTagObj> valIter = dict.values().iterator();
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
			ICFBamEnumTagObj obj;
			Iterator<ICFBamEnumTagObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFBamEnumTagObj readCachedEnumTagByEnumNameIdx( long TenantId,
		long EnumId,
		String Name )
	{
		ICFBamEnumTagObj obj = null;
		CFBamEnumTagByEnumNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredEnumId( EnumId );
		key.setRequiredName( Name );
		if( indexByEnumNameIdx != null ) {
			if( indexByEnumNameIdx.containsKey( key ) ) {
				obj = indexByEnumNameIdx.get( key );
			}
			else {
				Iterator<ICFBamEnumTagObj> valIter = members.values().iterator();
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
			Iterator<ICFBamEnumTagObj> valIter = members.values().iterator();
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

	public List<ICFBamEnumTagObj> readCachedEnumTagByPrevIdx( Long PrevTenantId,
		Long PrevId )
	{
		final String S_ProcName = "readCachedEnumTagByPrevIdx";
		CFBamEnumTagByPrevIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPrevIdxKey();
		key.setOptionalPrevTenantId( PrevTenantId );
		key.setOptionalPrevId( PrevId );
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>();
		if( indexByPrevIdx != null ) {
			Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict;
			if( indexByPrevIdx.containsKey( key ) ) {
				dict = indexByPrevIdx.get( key );
				int len = dict.size();
				ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
				Iterator<ICFBamEnumTagObj> valIter = dict.values().iterator();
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
			ICFBamEnumTagObj obj;
			Iterator<ICFBamEnumTagObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFBamEnumTagObj> readCachedEnumTagByNextIdx( Long NextTenantId,
		Long NextId )
	{
		final String S_ProcName = "readCachedEnumTagByNextIdx";
		CFBamEnumTagByNextIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newNextIdxKey();
		key.setOptionalNextTenantId( NextTenantId );
		key.setOptionalNextId( NextId );
		ArrayList<ICFBamEnumTagObj> arrayList = new ArrayList<ICFBamEnumTagObj>();
		if( indexByNextIdx != null ) {
			Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict;
			if( indexByNextIdx.containsKey( key ) ) {
				dict = indexByNextIdx.get( key );
				int len = dict.size();
				ICFBamEnumTagObj arr[] = new ICFBamEnumTagObj[len];
				Iterator<ICFBamEnumTagObj> valIter = dict.values().iterator();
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
			ICFBamEnumTagObj obj;
			Iterator<ICFBamEnumTagObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamEnumTagObj> cmp = new Comparator<ICFBamEnumTagObj>() {
			public int compare( ICFBamEnumTagObj lhs, ICFBamEnumTagObj rhs ) {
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
					CFBamEnumTagPKey lhsPKey = lhs.getPKey();
					CFBamEnumTagPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public void deepDisposeEnumTagByIdIdx( long TenantId,
		long Id )
	{
		ICFBamEnumTagObj obj = readCachedEnumTagByIdIdx( TenantId,
				Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeEnumTagByEnumTagTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeEnumTagByEnumTagTenantIdx";
		ICFBamEnumTagObj obj;
		List<ICFBamEnumTagObj> arrayList = readCachedEnumTagByEnumTagTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<ICFBamEnumTagObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeEnumTagByEnumIdx( long TenantId,
		long EnumId )
	{
		final String S_ProcName = "deepDisposeEnumTagByEnumIdx";
		ICFBamEnumTagObj obj;
		List<ICFBamEnumTagObj> arrayList = readCachedEnumTagByEnumIdx( TenantId,
				EnumId );
		if( arrayList != null )  {
			Iterator<ICFBamEnumTagObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeEnumTagByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "deepDisposeEnumTagByDefSchemaIdx";
		ICFBamEnumTagObj obj;
		List<ICFBamEnumTagObj> arrayList = readCachedEnumTagByDefSchemaIdx( DefSchemaTenantId,
				DefSchemaId );
		if( arrayList != null )  {
			Iterator<ICFBamEnumTagObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeEnumTagByEnumNameIdx( long TenantId,
		long EnumId,
		String Name )
	{
		ICFBamEnumTagObj obj = readCachedEnumTagByEnumNameIdx( TenantId,
				EnumId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeEnumTagByPrevIdx( Long PrevTenantId,
		Long PrevId )
	{
		final String S_ProcName = "deepDisposeEnumTagByPrevIdx";
		ICFBamEnumTagObj obj;
		List<ICFBamEnumTagObj> arrayList = readCachedEnumTagByPrevIdx( PrevTenantId,
				PrevId );
		if( arrayList != null )  {
			Iterator<ICFBamEnumTagObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeEnumTagByNextIdx( Long NextTenantId,
		Long NextId )
	{
		final String S_ProcName = "deepDisposeEnumTagByNextIdx";
		ICFBamEnumTagObj obj;
		List<ICFBamEnumTagObj> arrayList = readCachedEnumTagByNextIdx( NextTenantId,
				NextId );
		if( arrayList != null )  {
			Iterator<ICFBamEnumTagObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public ICFBamEnumTagObj updateEnumTag( ICFBamEnumTagObj Obj ) {
		ICFBamEnumTagObj obj = Obj;
		((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().updateEnumTag( schema.getAuthorization(),
			Obj.getEnumTagBuff() );
		obj = (ICFBamEnumTagObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	public void deleteEnumTag( ICFBamEnumTagObj Obj ) {
		ICFBamEnumTagObj obj = Obj;
		ICFBamEnumTagObj prev = obj.getOptionalLookupPrev();
		ICFBamEnumTagObj next = obj.getOptionalLookupNext();
		((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTag( schema.getAuthorization(),
			obj.getEnumTagBuff() );
		Obj.forget();
		if( prev != null ) {
			prev.read( true );
		}
		if( next != null ) {
			next.read( true );
		}
	}

	public void deleteEnumTagByIdIdx( long TenantId,
		long Id )
	{
		CFBamEnumTagPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		ICFBamEnumTagObj obj = readEnumTag( pkey );
		if( obj != null ) {
			ICFBamEnumTagEditObj editObj = (ICFBamEnumTagEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ICFBamEnumTagEditObj)obj.beginEdit();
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
		deepDisposeEnumTagByIdIdx( TenantId,
				Id );
	}

	public void deleteEnumTagByEnumTagTenantIdx( long TenantId )
	{
		CFBamEnumTagByEnumTagTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumTagTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByEnumTagTenantIdx == null ) {
			indexByEnumTagTenantIdx = new HashMap< CFBamEnumTagByEnumTagTenantIdxKey,
				Map< CFBamEnumTagPKey, ICFBamEnumTagObj > >();
		}
		if( indexByEnumTagTenantIdx.containsKey( key ) ) {
			Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict = indexByEnumTagTenantIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByEnumTagTenantIdx( schema.getAuthorization(),
				TenantId );
			Iterator<ICFBamEnumTagObj> iter = dict.values().iterator();
			ICFBamEnumTagObj obj;
			List<ICFBamEnumTagObj> toForget = new LinkedList<ICFBamEnumTagObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByEnumTagTenantIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByEnumTagTenantIdx( schema.getAuthorization(),
				TenantId );
		}
		deepDisposeEnumTagByEnumTagTenantIdx( TenantId );
	}

	public void deleteEnumTagByEnumIdx( long TenantId,
		long EnumId )
	{
		CFBamEnumTagByEnumIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredEnumId( EnumId );
		if( indexByEnumIdx == null ) {
			indexByEnumIdx = new HashMap< CFBamEnumTagByEnumIdxKey,
				Map< CFBamEnumTagPKey, ICFBamEnumTagObj > >();
		}
		if( indexByEnumIdx.containsKey( key ) ) {
			Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict = indexByEnumIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByEnumIdx( schema.getAuthorization(),
				TenantId,
				EnumId );
			Iterator<ICFBamEnumTagObj> iter = dict.values().iterator();
			ICFBamEnumTagObj obj;
			List<ICFBamEnumTagObj> toForget = new LinkedList<ICFBamEnumTagObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByEnumIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByEnumIdx( schema.getAuthorization(),
				TenantId,
				EnumId );
		}
		deepDisposeEnumTagByEnumIdx( TenantId,
				EnumId );
	}

	public void deleteEnumTagByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		CFBamEnumTagByDefSchemaIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		if( indexByDefSchemaIdx == null ) {
			indexByDefSchemaIdx = new HashMap< CFBamEnumTagByDefSchemaIdxKey,
				Map< CFBamEnumTagPKey, ICFBamEnumTagObj > >();
		}
		if( indexByDefSchemaIdx.containsKey( key ) ) {
			Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict = indexByDefSchemaIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByDefSchemaIdx( schema.getAuthorization(),
				DefSchemaTenantId,
				DefSchemaId );
			Iterator<ICFBamEnumTagObj> iter = dict.values().iterator();
			ICFBamEnumTagObj obj;
			List<ICFBamEnumTagObj> toForget = new LinkedList<ICFBamEnumTagObj>();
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
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByDefSchemaIdx( schema.getAuthorization(),
				DefSchemaTenantId,
				DefSchemaId );
		}
		deepDisposeEnumTagByDefSchemaIdx( DefSchemaTenantId,
				DefSchemaId );
	}

	public void deleteEnumTagByEnumNameIdx( long TenantId,
		long EnumId,
		String Name )
	{
		if( indexByEnumNameIdx == null ) {
			indexByEnumNameIdx = new HashMap< CFBamEnumTagByEnumNameIdxKey,
				ICFBamEnumTagObj >();
		}
		CFBamEnumTagByEnumNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newEnumNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredEnumId( EnumId );
		key.setRequiredName( Name );
		ICFBamEnumTagObj obj = null;
		if( indexByEnumNameIdx.containsKey( key ) ) {
			obj = indexByEnumNameIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByEnumNameIdx( schema.getAuthorization(),
				TenantId,
				EnumId,
				Name );
			obj.forget();
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByEnumNameIdx( schema.getAuthorization(),
				TenantId,
				EnumId,
				Name );
		}
		deepDisposeEnumTagByEnumNameIdx( TenantId,
				EnumId,
				Name );
	}

	public void deleteEnumTagByPrevIdx( Long PrevTenantId,
		Long PrevId )
	{
		CFBamEnumTagByPrevIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPrevIdxKey();
		key.setOptionalPrevTenantId( PrevTenantId );
		key.setOptionalPrevId( PrevId );
		if( indexByPrevIdx == null ) {
			indexByPrevIdx = new HashMap< CFBamEnumTagByPrevIdxKey,
				Map< CFBamEnumTagPKey, ICFBamEnumTagObj > >();
		}
		if( indexByPrevIdx.containsKey( key ) ) {
			Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict = indexByPrevIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByPrevIdx( schema.getAuthorization(),
				PrevTenantId,
				PrevId );
			Iterator<ICFBamEnumTagObj> iter = dict.values().iterator();
			ICFBamEnumTagObj obj;
			List<ICFBamEnumTagObj> toForget = new LinkedList<ICFBamEnumTagObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByPrevIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByPrevIdx( schema.getAuthorization(),
				PrevTenantId,
				PrevId );
		}
		deepDisposeEnumTagByPrevIdx( PrevTenantId,
				PrevId );
	}

	public void deleteEnumTagByNextIdx( Long NextTenantId,
		Long NextId )
	{
		CFBamEnumTagByNextIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newNextIdxKey();
		key.setOptionalNextTenantId( NextTenantId );
		key.setOptionalNextId( NextId );
		if( indexByNextIdx == null ) {
			indexByNextIdx = new HashMap< CFBamEnumTagByNextIdxKey,
				Map< CFBamEnumTagPKey, ICFBamEnumTagObj > >();
		}
		if( indexByNextIdx.containsKey( key ) ) {
			Map<CFBamEnumTagPKey, ICFBamEnumTagObj> dict = indexByNextIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByNextIdx( schema.getAuthorization(),
				NextTenantId,
				NextId );
			Iterator<ICFBamEnumTagObj> iter = dict.values().iterator();
			ICFBamEnumTagObj obj;
			List<ICFBamEnumTagObj> toForget = new LinkedList<ICFBamEnumTagObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByNextIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().deleteEnumTagByNextIdx( schema.getAuthorization(),
				NextTenantId,
				NextId );
		}
		deepDisposeEnumTagByNextIdx( NextTenantId,
				NextId );
	}

	/**
	 *	Move the CFBamEnumTagObj instance up in the chain.  The instance is always refreshed.
	 *
	 *	@return	CFBamEnumTagObj refreshed cache instance.
	 */
	public ICFBamEnumTagObj moveUpEnumTag( ICFBamEnumTagObj Obj ) {
		ICFBamEnumTagObj obj = null;
		if( null != Obj.getEdit() ) {
			throw new CFLibUsageException( getClass(),
				"moveUpEnumTag",
				"You cannot move an object that is being edited" );
		}
		CFBamEnumTagBuff buff = ((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().moveBuffUp( schema.getAuthorization(),
			Obj.getRequiredTenantId(),
			Obj.getRequiredId(),
			Obj.getBuff().getRequiredRevision() );
		if( buff != null ) {
			obj = schema.getEnumTagTableObj().newInstance();
			obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey() );
			obj.setBuff( buff );
			obj = (ICFBamEnumTagObj)obj.realise();
			ICFBamEnumTagObj prev = obj.getOptionalLookupPrev( true );
			ICFBamEnumTagObj next = obj.getOptionalLookupNext( true );
			if( next != null ) {
				ICFBamEnumTagObj gnext = next.getOptionalLookupNext( true );
			}
		}
		return( obj );
	}

	/**
	 *	Move the CFBamEnumTagObj instance down in the chain.  The instance is always refreshed.
	 *
	 *	@return	CFBamEnumTagObj refreshed cache instance.
	 */
	public ICFBamEnumTagObj moveDownEnumTag( ICFBamEnumTagObj Obj ) {
		ICFBamEnumTagObj obj = null;
		if( null != Obj.getEdit() ) {
			throw new CFLibUsageException( getClass(),
				"moveDownEnumTag",
				"You cannot move an object that is being edited" );
		}
		CFBamEnumTagBuff buff = ((ICFBamSchema)schema.getBackingStore()).getTableEnumTag().moveBuffDown( schema.getAuthorization(),
			Obj.getRequiredTenantId(),
			Obj.getRequiredId(),
			Obj.getBuff().getRequiredRevision() );
		if( buff != null ) {
			obj = schema.getEnumTagTableObj().newInstance();
			obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryEnumTag().newPKey() );
			obj.setBuff( buff );
			obj = (ICFBamEnumTagObj)obj.realise();
			ICFBamEnumTagObj prev = obj.getOptionalLookupPrev( true );
			if( prev != null ) {
				ICFBamEnumTagObj gprev = prev.getOptionalLookupPrev( true );
			}
			ICFBamEnumTagObj next = obj.getOptionalLookupNext( true );
		}
		return( obj );
	}
}
